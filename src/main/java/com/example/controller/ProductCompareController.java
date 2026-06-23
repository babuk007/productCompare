package com.example.controller;

import com.example.model.Product;
import com.example.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductCompareController {

    private final ProductService productService;

    @GetMapping("/compare/input")
    public String showProductSelection(Model model) {
        List<Product> products = productService.getAllProducts();
        model.addAttribute("products", products);
        return "product-compare-input"; // Assumes a Thymeleaf template named product-compare-input.html
    }

    @GetMapping("/compare")
    public String compareProducts(
            @RequestParam("product1Id") int product1Id,
            @RequestParam("product2Id") int product2Id,
            Model model) {

        Product product1 = productService.getProductById(product1Id);
        Product product2 = productService.getProductById(product2Id);

        model.addAttribute("product1", product1);
        model.addAttribute("product2", product2);

        return "product-compare-result"; // Assumes a Thymeleaf template named product-compare-result.html
    }
}

// Minimal Product.java (for context)
// package com.example.model;
// public class Product {
//     private int id;
//     private String name;
//     private String description;
//     public Product(int id, String name, String description) { this.id = id; this.name = name; this.description = description; }
//     public int getId() { return id; }
//     public void setId(int id) { this.id = id; }
//     public String getName() { return name; }
//     public void setName(String name) { this.name = name; }
//     public String getDescription() { return description; }
//     public void setDescription(String description) { this.description = description; }
// }

// Minimal ProductService.java (for context)
// package com.example.service;
// import com.example.model.Product;
// import org.springframework.stereotype.Service;
// import java.util.ArrayList;
// import java.util.List;
// import java.util.Optional;
// @Service
// public class ProductService {
//     private List<Product> products = new ArrayList<>();
//     public ProductService() {
//         products.add(new Product(1, "Laptop", "Powerful computing machine"));
//         products.add(new Product(2, "Smartphone", "Communication and entertainment device"));
//         products.add(new Product(3, "Monitor", "External display for computers"));
//         products.add(new Product(4, "Keyboard", "Input device"));
//     }
//     public List<Product> getAllProducts() {
//         return new ArrayList<>(products);
//     }
//     public Product getProductById(int id) {
//         return products.stream().filter(p -> p.getId() == id).findFirst().orElse(null);
//     }
// }