package com.api.model.test;

import static org.assertj.core.api.Assertions.assertThat;

import java.math.BigDecimal;
import java.util.Set;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import com.api.model.Stock;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;

class StockTest {

    private static Validator validator;

    @BeforeAll
    static void setUpValidator() {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    @Test
    void testValidStock() {
        Stock stock = new Stock(1, "TCS", new BigDecimal("1234.56"));
        Set<ConstraintViolation<Stock>> violations = validator.validate(stock);

        assertThat(violations).isEmpty();
    }

    @Test
    void testNameBlankValidation() {
        Stock stock = new Stock(1, "   ", new BigDecimal("123.45"));
        Set<ConstraintViolation<Stock>> violations = validator.validate(stock);

        assertThat(violations).hasSize(1);
        assertThat(violations.iterator().next().getMessage()).isEqualTo("Name is mandatory");
    }

    @Test
    void testPriceNullValidation() {
        Stock stock = new Stock(1, "Infosys", null);
        Set<ConstraintViolation<Stock>> violations = validator.validate(stock);

        assertThat(violations).hasSize(1);
        assertThat(violations.iterator().next().getMessage()).isEqualTo("Price cannot be null");
    }

    @Test
    void testPriceTooLowValidation() {
        Stock stock = new Stock(1, "Reliance", new BigDecimal("0.00"));
        Set<ConstraintViolation<Stock>> violations = validator.validate(stock);

        assertThat(violations).hasSize(1);
        assertThat(violations.iterator().next().getMessage()).isEqualTo("Price must be greater than 0");
    }

    @Test
    void testPriceTooHighValidation() {
        Stock stock = new Stock(1, "Wipro", new BigDecimal("20000.00"));
        Set<ConstraintViolation<Stock>> violations = validator.validate(stock);

        assertThat(violations).hasSize(1);
        assertThat(violations.iterator().next().getMessage()).isEqualTo("Price must be less than or equal to 10000");
    }

    @Test
    void testPriceFractionValidation() {
        Stock stock = new Stock(1, "HDFC", new BigDecimal("1234.567")); // 3 decimal places
        Set<ConstraintViolation<Stock>> violations = validator.validate(stock);

        assertThat(violations).hasSize(1);
        assertThat(violations.iterator().next().getMessage())
                .isEqualTo("Price must be a valid amount with up to 2 decimal places");
    }
}
