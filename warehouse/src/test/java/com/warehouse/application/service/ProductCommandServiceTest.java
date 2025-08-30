package com.dio.warehouse.application.service;

import com.dio.warehouse.application.command.CreateProductCommand;
import com.dio.warehouse.domain.model.Product;
import com.dio.warehouse.domain.repository.ProductRepository;
import com.dio.warehouse.infrastructure.messaging.StockEventPublisher;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ProductCommandServiceTest {

    @Test
    void create_shouldPersist_whenSkuNotExists() {
        var repo = mock(ProductRepository.class);
        var publisher = mock(StockEventPublisher.class);
        when(repo.findBySku("SKU-1")).thenReturn(Optional.empty());
        when(repo.save(any(Product.class))).thenAnswer(inv -> inv.getArgument(0));

        var service = new ProductCommandService(repo, publisher);
        var created = service.create(new CreateProductCommand("SKU-1", "Name","desc", new BigDecimal("10.00"), 5));

        assertNotNull(created.getId());
        assertEquals(5, created.getQuantity());
        verify(repo).save(any());
        verifyNoInteractions(publisher);
    }

    @Test
    void create_shouldFail_whenSkuExists() {
        var repo = mock(ProductRepository.class);
        var publisher = mock(StockEventPublisher.class);
        when(repo.findBySku("SAME")).thenReturn(Optional.of(mock(Product.class)));

        var service = new ProductCommandService(repo, publisher);
        assertThrows(IllegalArgumentException.class,
                () -> service.create(new CreateProductCommand("SAME", "n", null, new BigDecimal("1"), 0)));
    }
}
