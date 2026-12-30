package com.example.shop.product;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record CreateProductRequest(
        @NotBlank(message = "商品名称不能为空")
        @Size(max = 100, message = "商品名称不能超过 100 个字符")
        String name,

        @NotNull(message = "分类 ID 不能为空")
        @Positive(message = "分类 ID 必须是正整数")
        Long categoryId,

        @NotNull(message = "商品价格不能为空")
        @DecimalMin(value = "0.00", message = "商品价格不能小于 0")
        @Digits(integer = 8, fraction = 2, message = "商品价格最多有 8 位整数和 2 位小数")
        BigDecimal price,

        @NotBlank(message = "商品图片地址不能为空")
        @Size(max = 500, message = "商品图片地址不能超过 500 个字符")
        String image
) {
}
