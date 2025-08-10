package com.example.demo1.repository;

import com.example.demo1.model.Product;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ProductRepo {
    public List<Product> getProducts() {
        return List.of(
                new Product("iPhone 15", 999.99, "Smartphone cao cấp của Apple"),
                new Product("Samsung Galaxy S23", 899.50, "Điện thoại Android cao cấp"),
                new Product("MacBook Air M2", 1249.00, "Laptop siêu mỏng nhẹ của Apple"),
                new Product("Sony WH-1000XM5", 399.99, "Tai nghe chống ồn cao cấp"),
                new Product("Logitech MX Master 3S", 99.95, "Chuột không dây dành cho dân văn phòng")
        );
    }
}
