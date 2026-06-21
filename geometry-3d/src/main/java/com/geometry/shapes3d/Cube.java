package com.geometry.shapes3d;

public class Cube {
    private double side;

    public Cube(double side) {
        if (side <= 0) {
            throw new IllegalArgumentException("Размер стороны должен быть положительным");
        }
        this.side = side;
    }

    public double getSide() {
        return side;
    }

    public double calculateVolume() {
        return side * side * side;
    }

    public double calculateSurfaceArea() {
        return 6 * side * side;
    }

    @Override
    public String toString() {
        return String.format("Cube{Сторона=%.2f, Объем=%.2f, Площадь поверхности=%.2f}",
                side, calculateVolume(), calculateSurfaceArea());
    }
}
