package com.example.controller;

import com.example.model.Product;
import com.example.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;
import java.util.HashMap;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductCompareController {

    private final ProductService productService;

    // Modernized equivalent of the 'input' method for getting all products.
    // This endpoint allows clients to fetch a list of all products, which can then be used to select products for comparison.
    @GetMapping
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    // Modernized equivalent of the 'compare' method.
    // This endpoint takes two product IDs as request parameters and returns the details of both products.
    @GetMapping("/compare")
    public Map<String, Product> compareProducts(
            @RequestParam("product1Id") int product1Id,
            @RequestParam("product2Id") int product2Id) {

        Product product1 = productService.getProductById(product1Id);
        Product product2 = productService.getProductById(product2Id);

        // Returning products as a Map for clear identification in the JSON response
        Map<String, Product> comparisonResult = new HashMap<>();
        comparisonResult.put("product1", product1);
        comparisonResult.put("product2", product2);

        return comparisonResult;
    }
}