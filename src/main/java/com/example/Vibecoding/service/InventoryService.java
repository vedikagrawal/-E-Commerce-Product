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
        masterInventory.add(new Product(8L, "Gaming Laptop", "Electronics", 950.0, 5, "https://via.placeholder.com/150"));
        masterInventory.add(new Product(9L, "Wireless Mouse", "Electronics", 20.0, 3, "https://via.placeholder.com/150"));
        masterInventory.add(new Product(10L, "Formal Shirt", "Apparel", 40.0, 3, "https://via.placeholder.com/150"));
        masterInventory.add(new Product(11L, "Summer Dress", "Apparel", 55.0, 4, "https://via.placeholder.com/150"));
        masterInventory.add(new Product(12L, "Hiking Boots", "Footwear", 130.0, 5, "https://via.placeholder.com/150"));
        masterInventory.add(new Product(13L, "Canvas Sneakers", "Footwear", 60.0, 3, "https://via.placeholder.com/150"));
        masterInventory.add(new Product(14L, "Noise Cancelling Earbuds", "Electronics", 180.0, 4, "https://via.placeholder.com/150"));
        masterInventory.add(new Product(15L, "Wool Sweater", "Apparel", 70.0, 4, "https://via.placeholder.com/150"));
        masterInventory.add(new Product(16L, "Flip Flops", "Footwear", 15.0, 2, "https://via.placeholder.com/150"));
        masterInventory.add(new Product(17L, "Smartphone", "Electronics", 699.0, 5, "https://via.placeholder.com/150"));
        masterInventory.add(new Product(18L, "Yoga Pants", "Apparel", 35.0, 3, "https://via.placeholder.com/150"));
        masterInventory.add(new Product(19L, "Formal Loafers", "Footwear", 110.0, 4, "https://via.placeholder.com/150"));
        masterInventory.add(new Product(20L, "Portable Charger", "Electronics", 30.0, 3, "https://via.placeholder.com/150"));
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