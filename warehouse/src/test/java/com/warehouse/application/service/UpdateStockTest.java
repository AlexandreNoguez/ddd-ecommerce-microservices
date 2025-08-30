package com.dio.warehouse.application.service;

import com.dio.warehouse.application.command.UpdateStockCommand;
import com.dio.warehouse.domain.model.Product;
import com.dio.warehouse.domain.repository.ProductRepository;
import com.dio.warehouse.infrastructure.messaging.StockEventPublisher;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.UUID;

import static org.mockito.Mockito.*;

class UpdateStockTest {

    @Test
    void updateStock_shouldPublishEvent() {
        var repo = mock(ProductRepository.class);
        var publisher = mock(StockEventPublisher.class);
        var service = new ProductCommandService(repo, publisher);

        Product p = Product.create("SKU", "Name", null, new BigDecimal("10.00"), 10);
        UUID id = p.getId();
        when(repo.findById(id)).thenReturn(Optional.of(p));
        when(repo.save(any(Product.class))).thenAnswer(inv -> inv.getArgument(0));

        service.updateStock(new UpdateStockCommand(id, -3));

        verify(repo).save(any());
        verify(publisher).publish(any());
    }
}
