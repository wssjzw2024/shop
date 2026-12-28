package com.example.shop.product;

import java.math.BigDecimal;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class ProductServiceTest {

    @Autowired
    private ProductService productService;

    @Test
    void returnsAllProductsOrderedById() {
        List<Product> products = productService.findAll();

        assertThat(products).hasSize(3);
        assertThat(products)
                .extracting(Product::getId)
                .containsExactly(1L, 2L, 3L);
    }

    @Test
    void returnsProductById() {
        Product product = productService.findById(1).orElseThrow();

        assertThat(product.getName()).isEqualTo("轻便帆布包");
        assertThat(product.getCategory()).isEqualTo("通勤包");
        assertThat(product.getPrice()).isEqualByComparingTo(new BigDecimal("89.00"));
    }

    @Test
    void returnsEmptyWhenProductDoesNotExist() {
        assertThat(productService.findById(999)).isEmpty();
    }
}
