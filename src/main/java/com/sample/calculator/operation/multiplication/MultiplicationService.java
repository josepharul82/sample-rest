package com.sample.calculator.operation.multiplication;

import java.math.BigDecimal;

/**
 * Multiplication operation. Each calculator operation has its own service.
 */
public interface MultiplicationService {

    /**
     * Returns the exact product of the two operands.
     *
     * @throws IllegalArgumentException if either operand is null
     */
    BigDecimal multiply(BigDecimal left, BigDecimal right);
}
