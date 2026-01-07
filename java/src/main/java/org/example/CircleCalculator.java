package org.example;

public class CircleCalculator {
    public double calculateArea(double radius) {
        if (radius < 0) {
            throw new IllegalArgumentException("Radius cannot be negative");
        }
        return Math.PI * Math.pow(radius, 2);
    }

    public double calculateCircumference(double radius) {
        return 2 * Math.PI * radius;
    }
}
