package com.example.shop.product;

import java.math.BigDecimal;
import java.util.Set;
import java.util.stream.Collectors;

import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class CreateProductRequestTest {

    private static ValidatorFactory validatorFactory;
    private static Validator validator;

    @BeforeAll
    static void createValidator() {
        validatorFactory = Validation.buildDefaultValidatorFactory();
        validator = validatorFactory.getValidator();
    }

    @AfterAll
    static void closeValidatorFactory() {
        validatorFactory.close();
    }

    @Test
    void acceptsValidProductRequest() {
        CreateProductRequest request = new CreateProductRequest(
                "轻便帆布包",
                1L,
                new BigDecimal("89.00"),
                "https://example.com/bag.jpg"
        );

        assertThat(validator.validate(request)).isEmpty();
    }

    @Test
    void rejectsBlankProductName() {
        CreateProductRequest request = new CreateProductRequest(
                "   ", 1L, new BigDecimal("89.00"), "https://example.com/bag.jpg");

        assertThat(violatedFields(request)).contains("name");
    }

    @Test
    void rejectsNonPositiveCategoryId() {
        CreateProductRequest request = new CreateProductRequest(
                "轻便帆布包", 0L, new BigDecimal("89.00"), "https://example.com/bag.jpg");

        assertThat(violatedFields(request)).contains("categoryId");
    }

    @Test
    void rejectsPriceWithMoreThanTwoDecimalPlaces() {
        CreateProductRequest request = new CreateProductRequest(
                "轻便帆布包", 1L, new BigDecimal("89.001"), "https://example.com/bag.jpg");

        assertThat(violatedFields(request)).contains("price");
    }

    private Set<String> violatedFields(CreateProductRequest request) {
        return validator.validate(request).stream()
                .map(violation -> violation.getPropertyPath().toString())
                .collect(Collectors.toSet());
    }
}
