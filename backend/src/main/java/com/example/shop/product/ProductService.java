package com.example.shop.product;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

@Service
public class ProductService {

    private final ProductMapper productMapper;

    public ProductService(ProductMapper productMapper) {
        this.productMapper = productMapper;
    }

    public List<Product> findAll() {
        return productMapper.selectAllWithCategory();
    }

    public Optional<Product> findById(long id) {
        return Optional.ofNullable(productMapper.selectByIdWithCategory(id));
    }

    public ProductPage findPage(int page, int size, String keyword, Long categoryId) {
        String normalizedKeyword = keyword == null ? "" : keyword.trim();
        long total = productMapper.countFiltered(normalizedKeyword, categoryId);
        long offset = (long) (page - 1) * size;
        List<Product> products = productMapper.selectPageItems(
                offset, size, normalizedKeyword, categoryId
        );
        long totalPages = Math.ceilDiv(total, size);

        return new ProductPage(products, total, page, size, totalPages);
    }

    public record ProductPage(
            List<Product> items,
            long total,
            int page,
            int size,
            long totalPages
    ) {
    }
}
