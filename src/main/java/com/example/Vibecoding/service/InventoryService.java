package com.example.Vibecoding.service;

import com.example.Vibecoding.model.Product;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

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

    public List<Product> getFilteredProducts(List<String> categories, Double minPrice, Double maxPrice, Integer minRating, String sortBy) {

        // Server-side validation: if the range is inverted (e.g. a manipulated/bad request),
        // swap the bounds instead of silently returning zero results.
        if (minPrice != null && maxPrice != null && minPrice > maxPrice) {
            double temp = minPrice;
            minPrice = maxPrice;
            maxPrice = temp;
        }

        final Double finalMinPrice = minPrice;
        final Double finalMaxPrice = maxPrice;

        return masterInventory.stream()
                // Combinatorial Intersect Filtering with Graceful Null Handling
                .filter(p -> categories == null || categories.isEmpty() || categories.contains(p.getCategory()))
                .filter(p -> finalMinPrice == null || p.getPrice() >= finalMinPrice)
                .filter(p -> finalMaxPrice == null || p.getPrice() <= finalMaxPrice)
                .filter(p -> minRating == null || p.getRating() >= minRating)
                // The Vibe Check: Sorting
                .sorted((p1, p2) -> {
                    if (sortBy == null || sortBy.isEmpty()) return 0; // Default: no sort
                    if (sortBy.equals("priceAsc")) return p1.getPrice().compareTo(p2.getPrice());
                    if (sortBy.equals("priceDesc")) return p2.getPrice().compareTo(p1.getPrice());
                    if (sortBy.equals("ratingDesc")) return p2.getRating().compareTo(p1.getRating());
                    return 0;
                })
                .collect(Collectors.toList());
    }
}