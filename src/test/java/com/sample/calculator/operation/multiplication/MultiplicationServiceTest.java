package com.sample.calculator.operation.multiplication;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class MultiplicationServiceTest {
    private final MultiplicationService service = new MultiplicationServiceImpl();

    @Test
    void calculatesTheProduct() {
        assertThat(service.multiply(new BigDecimal("-2.5"), new BigDecimal("4")))
                .isEqualByComparingTo("-10");
    }

    @Test
    void rejectsMissingOperands() {
        assertThatThrownBy(() -> service.multiply(null, BigDecimal.ONE))
                .isInstanceOf(IllegalArgumentException.class).hasMessageContaining("left");
        assertThatThrownBy(() -> service.multiply(BigDecimal.ONE, null))
                .isInstanceOf(IllegalArgumentException.class).hasMessageContaining("right");
    }
}
