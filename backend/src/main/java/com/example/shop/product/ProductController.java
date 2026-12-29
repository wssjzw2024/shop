package com.example.shop.product;

import java.util.List;
import java.util.Optional;

import jakarta.validation.constraints.Size;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping(params = {"!page", "!size"})
    public List<Product> findAll() {
        return productService.findAll();
    }

    @GetMapping
    public ProductService.ProductPage findPage(
            @RequestParam Optional<Integer> page,
            @RequestParam Optional<Integer> size,
            @RequestParam(defaultValue = "")
            @Size(max = 100, message = "搜索词不能超过 100 个字符") String keyword,
            @RequestParam(defaultValue = "")
            @Size(max = 50, message = "分类名称不能超过 50 个字符") String category
    ) {
        int pageNumber = page.orElse(1);
        int pageSize = size.orElse(10);
        if (pageNumber < 1 || pageSize < 1 || pageSize > 100) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "分页参数无效");
        }

        return productService.findPage(pageNumber, pageSize, keyword, category);
    }

    @GetMapping("/categories")
    public List<String> findCategories() {
        return productService.findCategories();
    }

    @GetMapping("/{id}")
    public Product findById(@PathVariable long id) {
        return productService.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "商品不存在"));
    }
}
