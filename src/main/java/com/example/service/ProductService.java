package com.example.service;

import java.util.ArrayList;
import java.util.List;

import com.example.model.Product;

public class ProductService {

    private static List<Product> products = new ArrayList<>();

    static {
        products.add(new Product(1, "iPhone 15", 80000, "Apple", 128));
        products.add(new Product(2, "Galaxy S24", 75000, "Samsung", 256));
        products.add(new Product(3, "Pixel 9", 70000, "Google", 128));
    }

    public List<Product> getAllProducts() {
        return products;
    }

    public Product getProductById(int id) {
        return products.stream()
                .filter(p -> p.getId() == id)
                .findFirst()
                .orElse(null);
    }
}