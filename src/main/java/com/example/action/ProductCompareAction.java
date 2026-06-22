package com.example.action;

import java.util.List;

import com.opensymphony.xwork2.ActionSupport;
import com.example.model.Product;
import com.example.service.ProductService;

public class ProductCompareAction extends ActionSupport {

    private int product1Id;
    private int product2Id;

    private Product product1;
    private Product product2;

    private List<Product> products;

    ProductService service = new ProductService();

    public String input() {
        products = service.getAllProducts();
        return INPUT;
    }

    public String compare() {

        product1 = service.getProductById(product1Id);
        product2 = service.getProductById(product2Id);

        return SUCCESS;
    }

    public int getProduct1Id() {
        return product1Id;
    }

    public void setProduct1Id(int product1Id) {
        this.product1Id = product1Id;
    }

    public int getProduct2Id() {
        return product2Id;
    }

    public void setProduct2Id(int product2Id) {
        this.product2Id = product2Id;
    }

    public Product getProduct1() {
        return product1;
    }

    public Product getProduct2() {
        return product2;
    }

    public List<Product> getProducts() {
        return products;
    }
}