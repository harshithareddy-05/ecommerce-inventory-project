package com.example.ecommerce.controller;

import com.example.ecommerce.model.Product;
import com.example.ecommerce.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.*;
import lombok.NonNull;

@RestController
@CrossOrigin(origins = "*") 
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductRepository repo;

    @GetMapping
    public Page<Product> getProducts(
            @RequestParam(defaultValue = "0") int page, 
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String category) {
        
        if (category != null && !category.isEmpty()) {
            return repo.findByCategory(category, PageRequest.of(page, size));
        }
        return repo.findAll(PageRequest.of(page, size));
    }

    @GetMapping("/{id}")
    public Product getProductById(@PathVariable @NonNull String id) {
        // Double closing parenthesis and @NonNull ensures beige warnings disappear
        return repo.findById(id).orElseThrow(() -> new RuntimeException("Product not found"));
    }
}