package com.example.Vibecoding.service;

import com.example.Vibecoding.model.Product;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class InventoryService {

    private final List<Product> masterInventory = new ArrayList<>();

    public InventoryService() {
        // Seeding the master inventory
        masterInventory.add(new Product(1L, "Wireless Headphones", "Electronics", 120.0, 4, "https://via.placeholder.com/150"));
        masterInventory.add(new Product(2L, "Running Sneakers", "Footwear", 85.50, 5, "https://via.placeholder.com/150"));
        masterInventory.add(new Product(3L, "Cotton T-Shirt", "Apparel", 25.0, 3, "https://via.placeholder.com/150"));
        masterInventory.add(new Product(4L, "Smartwatch", "Electronics", 250.0, 5, "https://via.placeholder.com/150"));
        masterInventory.add(new Product(5L, "Leather Boots", "Footwear", 150.0, 4, "https://via.placeholder.com/150"));
        masterInventory.add(new Product(6L, "Denim Jacket", "Apparel", 90.0, 4, "https://via.placeholder.com/150"));
        masterInventory.add(new Product(7L, "Bluetooth Speaker", "Electronics", 45.0, 2, "https://via.placeholder.com/150"));
    }

    // We will add the core filtering logic here next
}