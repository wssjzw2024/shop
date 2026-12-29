package com.example.shop.product;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ProductController.class)
class ProductControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ProductService productService;

    @Test
    void returnsProductWhenItExists() throws Exception {
        given(productService.findById(1))
                .willReturn(Optional.of(new Product(
                        1L,
                        "轻便帆布包",
                        1L,
                        "通勤包",
                        new BigDecimal("89.00"),
                        "https://example.com/bag.jpg"
                )));

        mockMvc.perform(get("/api/products/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("轻便帆布包"));
    }

    @Test
    void returnsNotFoundWhenProductDoesNotExist() throws Exception {
        given(productService.findById(999)).willReturn(Optional.empty());

        mockMvc.perform(get("/api/products/999"))
                .andExpect(status().isNotFound());
    }

    @Test
    void defaultsToFirstPageWhenPaginationIsOmitted() throws Exception {
        given(productService.findPage(1, 10, "", null))
                .willReturn(new ProductService.ProductPage(List.of(), 0, 1, 10, 0));

        mockMvc.perform(get("/api/products"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.items").isArray())
                .andExpect(jsonPath("$.page").value(1))
                .andExpect(jsonPath("$.size").value(10));
    }

    @Test
    void defaultsToFirstPageWhenOnlySizeIsProvided() throws Exception {
        given(productService.findPage(1, 2, "", null))
                .willReturn(new ProductService.ProductPage(List.of(), 0, 1, 2, 0));

        mockMvc.perform(get("/api/products").param("size", "2"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.items").isArray())
                .andExpect(jsonPath("$.total").value(0))
                .andExpect(jsonPath("$.page").value(1))
                .andExpect(jsonPath("$.size").value(2))
                .andExpect(jsonPath("$.totalPages").value(0));
    }

    @Test
    void defaultsToTenItemsWhenOnlyPageIsProvided() throws Exception {
        given(productService.findPage(2, 10, "", null))
                .willReturn(new ProductService.ProductPage(List.of(), 0, 2, 10, 0));

        mockMvc.perform(get("/api/products").param("page", "2"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.page").value(2))
                .andExpect(jsonPath("$.size").value(10));
    }

    @Test
    void rejectsInvalidProductPageNumber() throws Exception {
        mockMvc.perform(get("/api/products").param("page", "0"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void rejectsInvalidProductPageSize() throws Exception {
        mockMvc.perform(get("/api/products").param("size", "101"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void passesSearchFiltersToService() throws Exception {
        given(productService.findPage(1, 2, "帆布", 1L))
                .willReturn(new ProductService.ProductPage(List.of(), 0, 1, 2, 0));

        mockMvc.perform(get("/api/products")
                        .param("page", "1")
                        .param("size", "2")
                        .param("keyword", "帆布")
                        .param("categoryId", "1"))
                .andExpect(status().isOk());
    }

    @Test
    void appliesFiltersWhenPaginationParametersAreOmitted() throws Exception {
        given(productService.findPage(1, 10, "帆布", 1L))
                .willReturn(new ProductService.ProductPage(List.of(), 0, 1, 10, 0));

        mockMvc.perform(get("/api/products")
                        .param("keyword", "帆布")
                        .param("categoryId", "1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.page").value(1))
                .andExpect(jsonPath("$.size").value(10));
    }

    @Test
    void rejectsInvalidCategoryId() throws Exception {
        mockMvc.perform(get("/api/products")
                        .param("page", "1")
                        .param("categoryId", "0"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void rejectsKeywordLongerThanOneHundredCharacters() throws Exception {
        String keyword = "a".repeat(101);

        mockMvc.perform(get("/api/products")
                        .param("page", "1")
                        .param("size", "2")
                        .param("keyword", keyword))
                .andExpect(status().isBadRequest());
    }

}
