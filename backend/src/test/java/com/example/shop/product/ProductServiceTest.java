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
    void returnsFirstPageOrderedByIdWhenNoFiltersAreProvided() {
        ProductService.ProductPage result = productService.findPage(1, 10, "", null);

        assertThat(result.items()).hasSize(3);
        assertThat(result.items())
                .extracting(Product::getId)
                .containsExactly(1L, 2L, 3L);
        assertThat(result.total()).isEqualTo(3);
    }

    @Test
    void returnsProductById() {
        Product product = productService.findById(1).orElseThrow();

        assertThat(product.getName()).isEqualTo("轻便帆布包");
        assertThat(product.getCategoryId()).isEqualTo(1L);
        assertThat(product.getCategory()).isEqualTo("通勤包");
        assertThat(product.getPrice()).isEqualByComparingTo(new BigDecimal("89.00"));
    }

    @Test
    void returnsEmptyWhenProductDoesNotExist() {
        assertThat(productService.findById(999)).isEmpty();
    }

    @Test
    void returnsRequestedProductPage() {
        ProductService.ProductPage result = productService.findPage(2, 2, "", null);

        assertThat(result.items()).extracting(Product::getId).containsExactly(3L);
        assertThat(result.total()).isEqualTo(3);
        assertThat(result.page()).isEqualTo(2);
        assertThat(result.size()).isEqualTo(2);
        assertThat(result.totalPages()).isEqualTo(2);
    }

    @Test
    void returnsNoItemsWhenPageIsBeyondLastPage() {
        ProductService.ProductPage result = productService.findPage(3, 2, "", null);

        assertThat(result.items()).isEmpty();
        assertThat(result.total()).isEqualTo(3);
        assertThat(result.totalPages()).isEqualTo(2);
    }

    @Test
    void filtersProductsBeforeApplyingPagination() {
        ProductService.ProductPage result = productService.findPage(1, 2, "帆布", 1L);

        assertThat(result.items()).extracting(Product::getId).containsExactly(1L);
        assertThat(result.items().getFirst().getCategoryId()).isEqualTo(1L);
        assertThat(result.items().getFirst().getCategory()).isEqualTo("通勤包");
        assertThat(result.total()).isEqualTo(1);
        assertThat(result.totalPages()).isEqualTo(1);
    }
}
