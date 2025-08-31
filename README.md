# E-commerce Microservices (DDD) — Spring Boot + RabbitMQ + Postgres

Projeto didático com **dois microsserviços** escritos em **Java 21 / Spring Boot 3** seguindo **DDD**, comunicação **síncrona (HTTP)** e **assíncrona (RabbitMQ)**, persistindo em **PostgreSQL**.
Serviços

warehouse — catálogo e estoque de produtos (fonte da verdade). Publica eventos stock.updated.

storefront — vitrine e pedidos. Orquestra pedidos via HTTP no warehouse e consome eventos de estoque para manter uma projeção local.

Status: pronto para rodar localmente (Docker Compose). Inclui exemplos de cURL e dicas de troubleshooting.

---

## Arquitetura (visão geral)

```
+------------------+        HTTP (sync)         +------------------+
|   storefront     |  ----------------------->  |    warehouse     |
|  (orders, view)  |  GET /products/{id}       |  (products/stock)|
|                  |  PATCH /products/{id}/... |                  |
+--------+---------+                            +---------+--------+
         |                                                ^
         |                          RabbitMQ (async)      |
         |        consume: q.stock.updated    publish: stock.updated
         v                                                |
+------------------+                            +---------+--------+
|  Local Projection |                            |   Domain Events |
| (product_view)    |                            |  StockUpdated    |
+------------------+                            +------------------+

                +-----------------------------------------------+
                |                 Infra local                   |
                |  Postgres (DB)  |  RabbitMQ UI (15672)        |
                +-----------------------------------------------+
```

### Fluxos principais

1. **Síncrono (consulta/validação)**
   `storefront` → **HTTP** → `warehouse` para consultar produtos e validar estoque antes de criar pedidos.

2. **Assíncrono (propagação de mudanças)**
   `warehouse` publica eventos `stock.updated` → `storefront` consome e **atualiza uma projeção local** (`product_view`).

---

## Pré-requisitos

- Docker + Docker Compose
- JDK **21** (ou 17) e Maven Wrapper (`./mvnw`) — já incluído nos projetos
- Porta 5432 (Postgres), 5672/15672 (RabbitMQ) e 8081/8082 (apps) livres

---

Subir tudo com Docker (recomendado)

Na raiz do repo (onde está compose.yml):

```bash
docker compose up -d
# Postgres: jdbc:postgresql://localhost:5432/ecommerce (admin/admin)
# RabbitMQ UI: http://localhost:15672 (guest/guest)
# Apps: warehouse:8081, storefront:8082 (ambos com context-path )
```

## Endpoints & cURL

### warehouse

- **Criar produto**
  `POST /products`

```bash
curl -X POST http://localhost:8081/api/products \
 -H "Content-Type: application/json" \
 -d '{"sku":"SKU-100","name":"Teclado","description":"ABNT2","price":349.90,"quantity":20}'
```

- **Buscar por ID**
  `GET /products/{id}`

```bash
curl http://localhost:8081/api/products/<PRODUCT_ID>
```

- **Buscar por nome**
  `GET /products?name=term`

```bash
curl "http://localhost:8081/api/products?name=teclado"
```

- **Atualizar estoque** (delta positivo/negativo)
  `PATCH /products/{id}/stock`

```bash
curl -X PATCH http://localhost:8081/api/products/<PRODUCT_ID>/stock \
 -H "Content-Type: application/json" \
 -d '{"delta": -5}'
```

> Ao atualizar, é publicado o evento `stock.updated` no RabbitMQ (exchange `stock.events`, routing `stock.updated`, queue `q.stock.updated`).

---

### storefront

- **Criar pedido** (valida estoque no warehouse e, se ok, desconta)
  `POST /orders`

```bash
curl -X POST http://localhost:8082/api/orders \
 -H "Content-Type: application/json" \
 -d '{"items":[{"productId":"<PRODUCT_ID>","quantity":2}]}'
```

- **Proxy de produto (HTTP → warehouse)**
  `GET /products-proxy/{id}`

```bash
curl http://localhost:8082/api/products-proxy/<PRODUCT_ID>
```

- **Projeção local de estoque (via eventos)**
  `GET /product-view`

```bash
curl http://localhost:8082/api/product-view
```

---

## RabbitMQ (UI)

- URL: **http://localhost:15672** (user: `guest` / pass: `guest`)
- Exchange: `stock.events`
- Queue: `q.stock.updated`
- Routing key: `stock.updated`

Dica: atualize o estoque no `warehouse` e observe a mensagem chegando na fila.
O `storefront` consome e persiste na tabela `product_view`.

---

## Testes

Executar testes unitários (cada serviço):

```bash
cd warehouse
./mvnw -B test

cd ../storefront
./mvnw -B test
```

> Em seguida você pode rodar `./mvnw verify` para _compile + test + package_.
> Para testes de integração com Postgres/RabbitMQ, considere **Testcontainers** (não obrigatório para o desafio).

---

## OpenAPI / Swagger (opcional)

Adicione nos `pom.xml` de cada serviço:

```xml
<dependency>
  <groupId>org.springdoc</groupId>
  <artifactId>springdoc-openapi-starter-webmvc-ui</artifactId>
  <version>2.6.0</version>
</dependency>
```

Rode o app e acesse:

- `warehouse`: http://localhost:8081/swagger-ui.html
- `storefront`: http://localhost:8082/swagger-ui.html

---

## Estrutura de pastas (DDD)

```
warehouse/
└─ src/main/java/com/dio/warehouse
   ├─ domain/           # entidades ricas, eventos e portas (sem Spring)
   ├─ application/      # casos de uso (command/query services)
   ├─ infrastructure/   # JPA, RabbitMQ, mappers, config
   └─ presentation/     # controllers REST, DTOs e exception handler

storefront/
└─ src/main/java/com/dio/storefront
   ├─ domain/           # agregados de Order e view model
   ├─ application/      # OrderService + ports (HTTP → warehouse)
   ├─ infrastructure/   # RestClient, Rabbit listener, JPA
   └─ presentation/     # controllers, DTOs e handler
```

---

## Commits Convencionais

Formato:

```
<type>(<scope>)!: <subject>
```

Tipos comuns: `feat`, `fix`, `docs`, `test`, `build`, `ci`, `chore`, `refactor`.
Escopos sugeridos: `warehouse-*`, `storefront-*`, `infra(docker)`, `docs`, `ci`.

### Husky + Commitlint (local)

```bash
npm i -D @commitlint/cli @commitlint/config-conventional husky
npx husky init
# .husky/commit-msg → npx --no -- commitlint --edit "$1"
# commitlint.config.js → extends: ['@commitlint/config-conventional']
```

---

## DESAFIOS FUTUROS

1. CI — GitHub Actions

Criar arquivo do workflow já está pronto em `.github/workflows/maven.yml`.
Ele fará **build + tests** para **ambos os serviços** com **Java 21** em matriz.

2. Gatilhos

- `push` e `pull_request` em qualquer branch

3. Jobs

- `build (matrix: warehouse, storefront)` – checkout, setup Java, cache Maven e `./mvnw -B verify` em cada pasta.

---

## Troubleshooting

- **Conexão Postgres**: confira `application.yml` e se o Docker está rodando.
- **Portas ocupadas**: feche outras instâncias que usam 8081/8082/5432/5672/15672.
- **RabbitMQ não recebe mensagens**: verifique a exchange `stock.events` e a binding `stock.updated` para a fila `q.stock.updated`.

---

## Licença

Projeto educativo. Use como base para estudos e portfólio 💙
