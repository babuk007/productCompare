package com.example.controller;

import java.util.List;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.model.Product;
import com.example.service.ProductService;

@Controller
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductComparisonController {

    private final ProductService productService;

    // Handles the request to display the product comparison form
    // Equivalent to the Struts 'input()' method
    @GetMapping("/compare/form")
    public String showComparisonForm(Model model) {
        List<Product> products = productService.getAllProducts();
        model.addAttribute("products", products);
        return "productCompareForm"; // Assumes a Thymeleaf template named productCompareForm.html
    }

    // Handles the request to compare two products based on their IDs
    // Equivalent to the Struts 'compare()' method
    @GetMapping("/compare")
    public String compareProducts(
            @RequestParam("product1Id") int product1Id,
            @RequestParam("product2Id") int product2Id,
            Model model) {

        Product product1 = productService.getProductById(product1Id);
        Product product2 = productService.getProductById(product2Id);

        model.addAttribute("product1", product1);
        model.addAttribute("product2", product2);

        return "productComparisonResult"; // Assumes a Thymeleaf template named productComparisonResult.html
    }
}