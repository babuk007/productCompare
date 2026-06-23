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

    /**
     * Handles GET requests to /products/compare to display the product comparison form.
     * It fetches all available products to populate a selection list in the view.
     * @param model The Spring Model to pass data to the view.
     * @return The name of the Thymeleaf template for the comparison form (e.g., "productCompareForm").
     */
    @GetMapping
    public String showProductCompareForm(Model model) {
        List<Product> products = productService.getAllProducts();
        model.addAttribute("products", products);
        return "productCompareForm";
    }

    /**
     * Handles GET requests to /products/compare/results to display the comparison of two selected products.
     * It retrieves two products by their IDs from the service layer and adds them to the model.
     * @param product1Id The ID of the first product to compare.
     * @param product2Id The ID of the second product to compare.
     * @param model The Spring Model to pass data to the view.
     * @return The name of the Thymeleaf template for the comparison results (e.g., "productCompareResults").
     */
    @GetMapping("/results")
    public String compareProducts(@RequestParam("product1Id") int product1Id,
                                  @RequestParam("product2Id") int product2Id,
                                  Model model) {

        Product product1 = productService.getProductById(product1Id);
        Product product2 = productService.getProductById(product2Id);

        model.addAttribute("product1", product1);
        model.addAttribute("product2", product2);

        return "productCompareResults";
    }
}