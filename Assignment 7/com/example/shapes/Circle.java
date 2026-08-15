package com.example.shapes;

import com.example.utils.MathUtils;

public class Circle {
    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    public double calculateArea() {
        return MathUtils.getPi() * radius * radius;
    }
}
