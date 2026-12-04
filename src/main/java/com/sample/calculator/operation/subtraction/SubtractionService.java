package com.sample.calculator.operation.subtraction;

import java.math.BigDecimal;

/**
 * Subtraction operation. Each calculator operation has its own service.
 */
public interface SubtractionService {

    /**
     * Returns the exact difference left minus right.
     *
     * @throws IllegalArgumentException if either operand is null
     */
    BigDecimal subtract(BigDecimal left, BigDecimal right);
}
