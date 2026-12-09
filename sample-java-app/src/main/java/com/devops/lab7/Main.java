package com.devops.lab7;

public final class Main {
    private Main() {
    }

    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        int left = 12;
        int right = 5;

        System.out.printf("%d + %d = %d%n", left, right, calculator.add(left, right));
        System.out.printf("%d - %d = %d%n", left, right, calculator.subtract(left, right));
        System.out.printf("%d * %d = %d%n", left, right, calculator.multiply(left, right));
        System.out.printf("%d / %d = %.1f%n", left, right, calculator.divide(left, right));
    }
}
