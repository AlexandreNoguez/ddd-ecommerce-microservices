package com.storefront.presentation.controller;

import com.storefront.domain.repository.ProductViewRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/product-view")
public class ProductViewController {
    private final ProductViewRepository repo;
    public ProductViewController(ProductViewRepository repo) { this.repo = repo; }

    @GetMapping
    public Object all() { return repo.findAll(); }
}
