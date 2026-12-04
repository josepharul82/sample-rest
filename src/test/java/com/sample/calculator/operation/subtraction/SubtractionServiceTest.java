package com.sample.calculator.operation.subtraction;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class SubtractionServiceTest {
    private final SubtractionService service = new SubtractionServiceImpl();

    @Test
    void calculatesTheDifference() {
        assertThat(service.subtract(new BigDecimal("10.5"), new BigDecimal("3.25")))
                .isEqualByComparingTo("7.25");
    }

    @Test
    void rejectsMissingOperands() {
        assertThatThrownBy(() -> service.subtract(null, BigDecimal.ONE))
                .isInstanceOf(IllegalArgumentException.class).hasMessageContaining("left");
        assertThatThrownBy(() -> service.subtract(BigDecimal.ONE, null))
                .isInstanceOf(IllegalArgumentException.class).hasMessageContaining("right");
    }
}
