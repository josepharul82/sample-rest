package com.sample.calculator.operation.subtraction;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class SubtractionServiceTest {

    private final SubtractionService subtractionService = new SubtractionServiceImpl();

    @Test
    void subtractsTwoPositiveNumbers() {
        assertThat(subtractionService.subtract(new BigDecimal("5"), new BigDecimal("3")))
                .isEqualByComparingTo("2");
    }

    @Test
    void returnsANegativeResultWhenRightIsGreater() {
        assertThat(subtractionService.subtract(new BigDecimal("3"), new BigDecimal("5")))
                .isEqualByComparingTo("-2");
    }

    @Test
    void subtractsANegativeNumber() {
        assertThat(subtractionService.subtract(new BigDecimal("1.5"), new BigDecimal("-1.5")))
                .isEqualByComparingTo("3");
    }

    @Test
    void subtractsZero() {
        assertThat(subtractionService.subtract(new BigDecimal("4.25"), new BigDecimal("0")))
                .isEqualByComparingTo("4.25");
    }

    @Test
    void subtractsDecimalOperandsWithoutRounding() {
        assertThat(subtractionService.subtract(new BigDecimal("3.30"), new BigDecimal("1.10")))
                .isEqualByComparingTo("2.20");
    }

    @Test
    void rejectsANullLeftOperand() {
        assertThatThrownBy(() -> subtractionService.subtract(null, BigDecimal.ONE))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("left");
    }

    @Test
    void rejectsANullRightOperand() {
        assertThatThrownBy(() -> subtractionService.subtract(BigDecimal.ONE, null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("right");
    }
}
