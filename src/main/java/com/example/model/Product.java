package com.example.model;

public class Product {

    private int id;
    private String name;
    private double price;
    private String brand;
    private int memory;

    public Product(int id, String name, double price,
                   String brand, int memory) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.brand = brand;
        this.memory = memory;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public String getBrand() {
        return brand;
    }

    public int getMemory() {
        return memory;
    }
}