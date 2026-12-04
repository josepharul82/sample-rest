package com.sample.calculator.operation.division;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class DivisionServiceTest {
    private final DivisionService service = new DivisionServiceImpl();

    @Test
    void calculatesTheQuotient() {
        assertThat(service.divide(new BigDecimal("7.5"), new BigDecimal("2")))
                .isEqualByComparingTo("3.75");
    }

    @Test
    void rejectsMissingOperands() {
        assertThatThrownBy(() -> service.divide(null, BigDecimal.ONE))
                .isInstanceOf(IllegalArgumentException.class).hasMessageContaining("left");
        assertThatThrownBy(() -> service.divide(BigDecimal.ONE, null))
                .isInstanceOf(IllegalArgumentException.class).hasMessageContaining("right");
    }

    @Test
    void rejectsZeroDivisors() {
        assertThatThrownBy(() -> service.divide(BigDecimal.ONE, new BigDecimal("0.0")))
                .isInstanceOf(ArithmeticException.class).hasMessageContaining("zero");
    }

    @Test
    void roundsRepeatingQuotientsToDecimal128Precision() {
        assertThat(service.divide(BigDecimal.ONE, new BigDecimal("3")))
                .isEqualByComparingTo("0.3333333333333333333333333333333333");
    }
}
