package com.devops.lab7;

public final class Calculator {
    public int add(int left, int right) {
        return left + right;
    }

    public int subtract(int left, int right) {
        return left - right;
    }

    public int multiply(int left, int right) {
        return left * right;
    }

    public double divide(int dividend, int divisor) {
        if (divisor == 0) {
            throw new IllegalArgumentException("Không thể chia cho 0");
        }
        return (double) dividend / divisor;
    }

    public boolean isPositive(int value) {
        return value > 0;
    }
}
