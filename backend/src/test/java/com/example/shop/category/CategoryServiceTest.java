package com.example.shop.category;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class CategoryServiceTest {
    @Autowired
    private CategoryService categoryService;

    @Test
    void returnsCategoriesOrderedById() {
        List<Category> categories = categoryService.findAll();

        assertThat(categories).extracting(Category::getName)
                .containsExactly("通勤包", "手提包", "收纳包");
    }
}
