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
    void returnsAnExactDecimalResult() {
        assertThat(divisionService.divide(new BigDecimal("10"), new BigDecimal("4")))
                .isEqualByComparingTo("2.5");
    }

    @Test
    void dividesANegativeNumber() {
        assertThat(divisionService.divide(new BigDecimal("-6"), new BigDecimal("3")))
                .isEqualByComparingTo("-2");
    }

    @Test
    void dividingZeroGivesZero() {
        assertThat(divisionService.divide(BigDecimal.ZERO, new BigDecimal("5")))
                .isEqualByComparingTo("0");
    }

    @Test
    void roundsANonTerminatingResultTo16SignificantDigits() {
        assertThat(divisionService.divide(BigDecimal.ONE, new BigDecimal("3")))
                .isEqualByComparingTo("0.3333333333333333");
    }

    @Test
    void rejectsADivisionByZero() {
        assertThatThrownBy(() -> divisionService.divide(new BigDecimal("5"), BigDecimal.ZERO))
                .isInstanceOf(DivisionByZeroException.class)
                .hasMessageContaining("zero");
    }

    @Test
    void rejectsADivisionByAZeroWrittenWithDecimals() {
        assertThatThrownBy(() -> divisionService.divide(new BigDecimal("5"), new BigDecimal("0.00")))
                .isInstanceOf(DivisionByZeroException.class);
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
