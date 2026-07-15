package com.example.Vibecoding.controller;

import com.example.Vibecoding.model.Product;
import com.example.Vibecoding.service.InventoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = "*") // Allows the frontend to fetch data without CORS errors
public class ProductController {

    @Autowired
    private InventoryService inventoryService;

    @GetMapping
    public List<Product> getProducts(
            @RequestParam(required = false) List<String> categories,
            @RequestParam(required = false) Double minPrice,
            @RequestParam(required = false) Double maxPrice,
            @RequestParam(required = false) Integer minRating,
            @RequestParam(required = false) String sortBy) {

        return inventoryService.getFilteredProducts(categories, minPrice, maxPrice, minRating, sortBy);
    }
}