package com.sample.calculator.operation.subtraction;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class SubtractionTest {

    @Test
    void shouldSubtractTwoNumbers() {
        Subtraction subtraction = new Subtraction();
        assertEquals(2.0, subtraction.compute(5.0, 3.0));
    }
}