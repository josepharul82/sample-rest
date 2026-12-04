package com.sample.calculator.operation.multiplication;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class MultiplicationServiceImpl implements MultiplicationService {

    @Override
    public BigDecimal multiply(BigDecimal left, BigDecimal right) {
        if (left == null) {
            throw new IllegalArgumentException("left operand is required");
        }
        if (right == null) {
            throw new IllegalArgumentException("right operand is required");
        }
        return left.multiply(right);
    }
}
