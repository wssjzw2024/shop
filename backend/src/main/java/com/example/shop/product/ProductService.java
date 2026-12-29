package com.example.shop.product;

import java.util.List;
import java.util.Optional;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import org.springframework.stereotype.Service;

@Service
public class ProductService {

    private final ProductMapper productMapper;

    public ProductService(ProductMapper productMapper) {
        this.productMapper = productMapper;
    }

    public List<Product> findAll() {
        return productMapper.selectList(
                Wrappers.<Product>lambdaQuery().orderByAsc(Product::getId)
        );
    }

    public Optional<Product> findById(long id) {
        return Optional.ofNullable(productMapper.selectById(id));
    }

    public ProductPage findPage(int page, int size, String keyword, String category) {
        String normalizedKeyword = keyword == null ? "" : keyword.trim();
        String normalizedCategory = category == null ? "" : category.trim();
        long total = productMapper.countFiltered(normalizedKeyword, normalizedCategory);
        long offset = (long) (page - 1) * size;
        List<Product> products = productMapper.selectPageItems(
                offset, size, normalizedKeyword, normalizedCategory
        );
        long totalPages = Math.ceilDiv(total, size);

        return new ProductPage(products, total, page, size, totalPages);
    }

    public List<String> findCategories() {
        return productMapper.selectCategories();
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
