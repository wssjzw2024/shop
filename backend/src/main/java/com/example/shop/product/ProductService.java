package com.example.shop.product;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

@Service
public class ProductService {

    private final List<Product> products = List.of(
            new Product(1, "轻便帆布包", "通勤包", new BigDecimal("89.00"),
                    "https://images.unsplash.com/photo-1590874103328-eac38a683ce7?w=640"),
            new Product(2, "日常手提包", "手提包", new BigDecimal("129.00"),
                    "https://images.unsplash.com/photo-1590874103328-eac38a683ce7?w=640"),
            new Product(3, "旅行收纳包", "收纳包", new BigDecimal("59.00"),
                    "https://images.unsplash.com/photo-1590874103328-eac38a683ce7?w=640")
    );

    public List<Product> findAll() {
        return products;
    }

    public Optional<Product> findById(long id) {
        return products.stream()
                .filter(product -> product.id() == id)
                .findFirst();
    }
}
