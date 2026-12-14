
package com.example.product.repository;

import com.example.product.Product;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class ProductRepository {

    private final List<Product> products = new ArrayList<>();

    public ProductRepository() {
        products.add(Product.newBuilder()
                .setProductId(1)
                .setName("Wireless Mouse")
                .setDescription("Wireless optical mouse")
                .setPrice(29.99)
                .setAvailable(true)
                .setCategory("Electronics")
                .setRating(4.6f)
                .build());

        products.add(Product.newBuilder()
                .setProductId(2)
                .setName("Mechanical Keyboard")
                .setDescription("RGB mechanical keyboard")
                .setPrice(89.50)
                .setAvailable(true)
                .setCategory("Electronics")
                .setRating(4.8f)
                .build());

        products.add(Product.newBuilder()
                .setProductId(3)
                .setName("Clean Architecture")
                .setDescription("Guide to Software Structure and Design")
                .setPrice(42.00)
                .setAvailable(true)
                .setCategory("Books")
                .setRating(4.9f)
                .build());

        products.add(Product.newBuilder()
                .setProductId(4)
                .setName("Designing Data-Intensive Applications")
                .setDescription("The Big Ideas Begind Systems")
                .setPrice(54.90)
                .setAvailable(false)
                .setCategory("Books")
                .setRating(5.0f)
                .build());

        products.add(Product.newBuilder()
                .setProductId(5)
                .setName("Desk Lamp")
                .setDescription("Led desk lamp")
                .setPrice(34.99)
                .setAvailable(true)
                .setCategory("Home")
                .setRating(4.4f)
                .build());

        products.add(Product.newBuilder()
                .setProductId(6)
                .setName("Coffee Mug")
                .setDescription("Ceramic mug")
                .setPrice(14.50)
                .setAvailable(false)
                .setCategory("Home")
                .setRating(4.2f)
                .build());

        products.add(Product.newBuilder()
                .setProductId(7)
                .setName("USB-C Hub")
                .setDescription("Multiport USB-C adapter")
                .setPrice(39.99)
                .setAvailable(true)
                .setCategory("Accessories")
                .setRating(4.5f)
                .build());
    }

    public Optional<com.example.product.Product> findById(int productId) {
        return products.stream()
                .filter(p -> p.getProductId() == productId)
                .findFirst();
    }

    public List<com.example.product.Product> findAll() {
        return new ArrayList<>(products);
    }

    public List<com.example.product.Product> findAvailable() {
        return products.stream()
                .filter(Product::getAvailable)
                .collect(Collectors.toList());
    }
}