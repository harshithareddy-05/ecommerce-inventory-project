package com.example.ecommerce.controller;

import com.example.ecommerce.service.InventoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/inventory")
@RequiredArgsConstructor
@CrossOrigin(origins = "*") // Allows React (port 3000) to talk to Spring (port 8080)
public class InventoryController {

    private final InventoryService inventoryService;

    @PostMapping("/purchase/{id}")
    public void purchaseItem(@PathVariable String id) {
        inventoryService.updateStock(id, -1);
    }

    @PostMapping("/cancel/{id}")
    public void cancelOrder(@PathVariable String id) {
        inventoryService.updateStock(id, 1);
    }
}