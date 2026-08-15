package com.example.test;

import com.example.math.Calculator;

public class MathTest {
    public static void main(String[] args) {
        Calculator calc = new Calculator();
        System.out.println("Testing Calculator:");
        System.out.println("5 + 3 = " + calc.add(5, 3));
        System.out.println("5 - 3 = " + calc.subtract(5, 3));
    }
}
