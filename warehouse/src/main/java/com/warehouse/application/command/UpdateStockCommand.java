package com.warehouse.application.command;

import com.fasterxml.jackson.annotation.JsonAlias;
import java.util.UUID;

public class UpdateStockCommand {
    private UUID productId;

    @JsonAlias("quantity") // permite enviar "quantity" no JSON
    private int delta;      // positivo repõe, negativo reduz

    public UpdateStockCommand() {}

    public UpdateStockCommand(UUID productId, int delta) {
        this.productId = productId;
        this.delta = delta;
    }

    // Métodos no estilo record que o serviço chama
    public UUID productId() { return productId; }
    public int delta() { return delta; }

    // Getters/Setters padrão (se precisar)
    public UUID getProductId() { return productId; }
    public void setProductId(UUID productId) { this.productId = productId; }
    public int getDelta() { return delta; }
    public void setDelta(int delta) { this.delta = delta; }
}
