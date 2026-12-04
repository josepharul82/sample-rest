package com.sample.calculator.operation.division;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class DivisionServiceTest {

    private final DivisionService divisionService = new DivisionServiceImpl();

    @Test
    void dividesTwoPositiveNumbers() {
        assertThat(divisionService.divide(new BigDecimal("6"), new BigDecimal("3")))
                .isEqualByComparingTo("2");
    }

    @Test
    void dividesByANegativeNumber() {
        assertThat(divisionService.divide(new BigDecimal("7.5"), new BigDecimal("-2.5")))
                .isEqualByComparingTo("-3");
    }

    @Test
    void roundsANonTerminatingResultToSixteenSignificantDigits() {
        assertThat(divisionService.divide(new BigDecimal("1"), new BigDecimal("3")))
                .isEqualByComparingTo("0.3333333333333333");
    }

    @Test
    void rejectsADivisionByZero() {
        assertThatThrownBy(() -> divisionService.divide(BigDecimal.ONE, new BigDecimal("0.0")))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("zero");
    }

    @Test
    void rejectsANullLeftOperand() {
        assertThatThrownBy(() -> divisionService.divide(null, BigDecimal.ONE))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("left");
    }

    @Test
    void rejectsANullRightOperand() {
        assertThatThrownBy(() -> divisionService.divide(BigDecimal.ONE, null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("right");
    }
}
