package com.sample.calculator.operation.division;

import java.math.BigDecimal;

/**
 * Division operation. Each calculator operation has its own service.
 */
public interface DivisionService {

    /**
     * Returns left divided by right, rounded to 16 significant digits.
     *
     * @throws IllegalArgumentException if either operand is null or if right is zero
     */
    BigDecimal divide(BigDecimal left, BigDecimal right);
}
