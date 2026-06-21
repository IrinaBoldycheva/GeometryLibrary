package com.geometry.shapes3d;

public class Sphere {
    private double radius;

    public Sphere(double radius) {
        if (radius <= 0) {
            throw new IllegalArgumentException("Радиус должен быть положительным");
        }
        this.radius = radius;
    }

    public double getRadius() {
        return radius;
    }

    public double calculateVolume() {
        return (4.0 / 3.0) * Math.PI * radius * radius * radius;
    }

    public double calculateSurfaceArea() {
        return 4 * Math.PI * radius * radius;
    }

    @Override
    public String toString() {
        return String.format("Sphere{радиус=%.2f, объем=%.2f, Площадь поверхности=%.2f}",
                radius, calculateVolume(), calculateSurfaceArea());
    }
}