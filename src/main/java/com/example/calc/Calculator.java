package com.example.calc;

public class Calculator {
    public int add(int a, int b) { return a + b; }

    public int div(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("b must not be 0");
        }
        // test auto jenkins
        return a / b;
    }
}
