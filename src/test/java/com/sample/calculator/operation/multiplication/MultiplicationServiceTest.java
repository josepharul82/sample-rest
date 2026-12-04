package com.sample.calculator.operation.multiplication;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class MultiplicationServiceTest {

    private final MultiplicationService multiplicationService = new MultiplicationServiceImpl();

    @Test
    void multipliesTwoPositiveNumbers() {
        assertThat(multiplicationService.multiply(new BigDecimal("2"), new BigDecimal("3")))
                .isEqualByComparingTo("6");
    }

    @Test
    void multipliesAPositiveAndANegativeNumber() {
        assertThat(multiplicationService.multiply(new BigDecimal("-2"), new BigDecimal("3")))
                .isEqualByComparingTo("-6");
    }

    @Test
    void multipliesByZero() {
        assertThat(multiplicationService.multiply(new BigDecimal("0"), new BigDecimal("4.25")))
                .isEqualByComparingTo("0");
    }

    @Test
    void multipliesDecimalOperandsWithoutRounding() {
        assertThat(multiplicationService.multiply(new BigDecimal("1.5"), new BigDecimal("2")))
                .isEqualByComparingTo("3");
    }

    @Test
    void rejectsANullLeftOperand() {
        assertThatThrownBy(() -> multiplicationService.multiply(null, BigDecimal.ONE))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("left");
    }

    @Test
    void rejectsANullRightOperand() {
        assertThatThrownBy(() -> multiplicationService.multiply(BigDecimal.ONE, null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("right");
    }
}
