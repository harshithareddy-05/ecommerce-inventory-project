package com.example.ecommerce.config;

import com.example.ecommerce.model.Product;
import com.example.ecommerce.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Slf4j
@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final ProductRepository productRepository;
    private static final Random random = new Random();

    @Override
    @SuppressWarnings("null")
    public void run(String... args) {
        if (productRepository.count() == 0) {
            log.info("Seeding database with 150 unique products...");
            List<Product> products = generateProducts();
            
            if (products != null) {
                productRepository.saveAll(products);
                log.info("Database seeded successfully with {} products", products.size());
            }
        }
    }

    private List<Product> generateProducts() {
        List<Product> products = new ArrayList<>();

        String[] footwear = {"Running Shoes Pro", "Leather Sneakers", "Hiking Boots", "Canvas Shoes", "Sport Cleats"};
        String[] apparel = {"Cotton T-Shirt", "Denim Jacket", "Hoodie Fleece", "Yoga Leggings", "Wool Sweater"};
        String[] accessories = {"Leather Watch", "Sunglasses", "Wallet", "Belt", "Smartwatch"};
        String[] travel = {"Carry-On Luggage", "Travel Backpack", "Passport Holder", "Travel Adapter", "Neck Pillow"};
        String[] electronics = {"Wireless Earbuds", "Bluetooth Speaker", "Power Bank", "Webcam HD", "Keyboard"};

        for (int i = 0; i < 30; i++) {
            products.add(createProduct(footwear[i % 5], "Footwear", i));
            products.add(createProduct(apparel[i % 5], "Apparel", i + 30));
            products.add(createProduct(accessories[i % 5], "Accessories", i + 60));
            products.add(createProduct(travel[i % 5], "Travel", i + 90));
            products.add(createProduct(electronics[i % 5], "Electronics", i + 120));
        }
        return products;
    }

    private Product createProduct(String name, String category, int index) {
        return Product.builder()
                .name("Premium " + name)
                .category(category)
                .description("High-quality " + name + " designed for durability and style.")
                .price(999 + random.nextInt(10000))
                .stock(5 + random.nextInt(50))
                .imageUrl(generateUniqueImageUrl(category, index))
                .build();
    }

    private String generateUniqueImageUrl(String category, int index) {
        // Hand-picked IDs to match your categories perfectly
        String photoId = switch (category) {
            case "Footwear" -> "photo-1542291026-7eec264c27ff";    // Red Shoe
            case "Apparel" -> "photo-1591047139829-d91aecb6caea";     // Jacket
            case "Accessories" -> "photo-1523275335684-37898b6baf30"; // Watch
            case "Travel" -> "photo-1548036328-c9fa89d128fa";      // Backpack
            case "Electronics" -> "photo-1505740420928-5e560c06d30e"; // Headphones
            default -> "photo-1523275335684-37898b6baf30";
        };

        // By changing the 'w' (width) by the index, we trick the browser into 
        // seeing every single image as a unique file, even if they are the same type.
        return String.format("https://images.unsplash.com/%s?auto=format&fit=crop&w=%d&q=80", 
                             photoId, 400 + index);
    }
}