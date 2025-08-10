package com.example.demo1.model;

public class Product {
    private String productName;
    private double productPrice;
    private String description;

    public Product() {
    }

    public Product(String productName, double productPrice, String description) {
        this.productName = productName;
        this.productPrice = productPrice;
        this.description = description;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public double getProductPrice() {
        return productPrice;
    }

    public void setProductPrice(double productPrice) {
        this.productPrice = productPrice;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

}
