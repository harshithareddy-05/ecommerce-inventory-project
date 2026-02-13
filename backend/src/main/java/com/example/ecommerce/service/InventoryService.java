package com.example.ecommerce.service;

import com.example.ecommerce.model.Product;
import com.example.ecommerce.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.NonNull;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class InventoryService {

    private final ProductRepository repo;

    public Product updateStock(@NonNull String productId, int quantityChange) {
        Product product = repo.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        int newStock = product.getStock() + quantityChange;
        
        if (newStock < 0) {
            throw new RuntimeException("Insufficient stock for: " + product.getName());
        }

        product.setStock(newStock);
        return repo.save(product);
    }
}