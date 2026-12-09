package com.devops.lab7;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CalculatorTest {
    private final Calculator calculator = new Calculator();

    @Test
    void addsSignedNumbers() {
        assertEquals(7, calculator.add(12, -5));
    }

    @Test
    void subtractsInOperandOrder() {
        assertEquals(-7, calculator.subtract(5, 12));
    }

    @Test
    void multipliesSignedNumbers() {
        assertEquals(-60, calculator.multiply(12, -5));
    }

    @Test
    void dividesWithoutTruncation() {
        assertEquals(2.4, calculator.divide(12, 5), 0.000001);
    }

    @Test
    void rejectsZeroDivisor() {
        assertThrows(IllegalArgumentException.class, () -> calculator.divide(12, 0));
    }

    @Test
    void zeroAndNegativeNumbersAreNotPositive() {
        assertTrue(calculator.isPositive(1));
        assertFalse(calculator.isPositive(0));
        assertFalse(calculator.isPositive(-1));
    }
}
