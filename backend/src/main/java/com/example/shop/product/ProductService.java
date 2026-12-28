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
}
