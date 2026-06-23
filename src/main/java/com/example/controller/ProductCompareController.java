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
@RequestMapping("/products/compare")
@RequiredArgsConstructor
public class ProductCompareController {

    private final ProductService productService;

    @GetMapping("/input")
    public String showCompareInput(Model model) {
        List<Product> products = productService.getAllProducts();
        model.addAttribute("products", products);
        return "compare-input"; // Assuming 'compare-input.html' or 'compare-input.jsp' view exists
    }

    @GetMapping("/result")
    public String compareProducts(
            @RequestParam("product1Id") int product1Id,
            @RequestParam("product2Id") int product2Id,
            Model model) {

        Product product1 = productService.getProductById(product1Id);
        Product product2 = productService.getProductById(product2Id);

        model.addAttribute("product1", product1);
        model.addAttribute("product2", product2);

        return "compare-result"; // Assuming 'compare-result.html' or 'compare-result.jsp' view exists
    }
}