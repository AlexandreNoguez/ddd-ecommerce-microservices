FROM maven:3.9-eclipse-temurin-21 AS builder

WORKDIR /app

# Copie o código-fonte para o contêiner
COPY pom.xml .
COPY src ./src

# Execute o build para gerar o JAR
RUN mvn clean package -DskipTests

# Etapa 2: Runtime
FROM eclipse-temurin:21-jre

WORKDIR /app

# Copie o arquivo JAR gerado na etapa anterior
COPY --from=builder /app/target/*.jar app.jar

# Porta usada pela aplicação
EXPOSE 8080

# Comando para rodar a aplicação
ENTRYPOINT ["java", "-jar", "app.jar"]
