package com.sample.calculator.operation.division;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.MathContext;

@Service
public class DivisionServiceImpl implements DivisionService {

    @Override
    public BigDecimal divide(BigDecimal left, BigDecimal right) {
        if (left == null) {
            throw new IllegalArgumentException("left operand is required");
        }
        if (right == null) {
            throw new IllegalArgumentException("right operand is required");
        }
        if (right.signum() == 0) {
            throw new IllegalArgumentException("right operand must not be zero");
        }
        return left.divide(right, MathContext.DECIMAL64);
    }
}
