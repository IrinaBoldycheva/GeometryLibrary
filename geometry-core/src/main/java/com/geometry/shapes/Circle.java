package com.geometry.shapes;

public class Circle {
    private double radius;

    public Circle(double radius) {
        if (radius <= 0) {
            throw new IllegalArgumentException("Радиус должен быть положительным");
        }
        this.radius = radius;
    }

    public double getRadius() {
        return radius;
    }

    public double calculateArea() {
        return Math.PI * radius * radius;
    }

    public double calculatePerimeter() {
        return 2 * Math.PI * radius;
    }

    public double calculateDiameter() {
        return 2 * radius;
    }

    @Override
    public String toString() {
        return String.format("Circle{радиус=%.2f, диаметр=%.2f, площадь=%.2f, периметр=%.2f}",
                radius, calculateDiameter(), calculateArea(), calculatePerimeter());
    }
}
