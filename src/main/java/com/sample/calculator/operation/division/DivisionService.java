package com.sample.calculator.operation.division;

import java.math.BigDecimal;

/**
 * Division operation. Each calculator operation has its own service.
 */
public interface DivisionService {

    /**
     * Returns left / right. An exact result is returned as is; a non-terminating
     * result (for example 1 / 3) is rounded to 16 significant digits.
     *
     * @throws IllegalArgumentException if either operand is null
     * @throws DivisionByZeroException  if right is zero
     */
    BigDecimal divide(BigDecimal left, BigDecimal right);
}
