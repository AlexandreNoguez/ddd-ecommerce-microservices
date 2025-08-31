package com.storefront.application.port;

import java.util.UUID;

public interface StockCommandGateway {
    void applyDelta(UUID productId, int delta);
}
