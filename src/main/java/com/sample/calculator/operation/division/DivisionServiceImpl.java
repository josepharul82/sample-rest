package com.sample.calculator.operation.division;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.MathContext;

@Service
public class DivisionServiceImpl implements DivisionService {

    /** 16 significant digits, rounded half-even. */
    private static final MathContext PRECISION = MathContext.DECIMAL64;

    @Override
    public BigDecimal divide(BigDecimal left, BigDecimal right) {
        if (left == null) {
            throw new IllegalArgumentException("left operand is required");
        }
        if (right == null) {
            throw new IllegalArgumentException("right operand is required");
        }
        // signum() and not equals(BigDecimal.ZERO): 0.00 is not equal to 0 for equals().
        if (right.signum() == 0) {
            throw new DivisionByZeroException();
        }
        return left.divide(right, PRECISION);
    }
}
