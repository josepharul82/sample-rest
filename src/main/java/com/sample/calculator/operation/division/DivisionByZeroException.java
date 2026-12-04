package com.sample.calculator.operation.division;

/**
 * Thrown when the right operand (the divisor) of a division is zero.
 */
public class DivisionByZeroException extends IllegalArgumentException {

    public DivisionByZeroException() {
        super("division by zero is not allowed");
    }
}
