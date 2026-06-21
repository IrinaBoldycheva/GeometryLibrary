package com.geometry.shapes;

public class Rectangle {
    private double width;
    private double height;

    public Rectangle(double width, double height) {
        if (width <= 0 || height <= 0) {
            throw new IllegalArgumentException("Высота  и ширина должны быть положительными");
        }
        this.width = width;
        this.height = height;
    }

    public double getWidth() {
        return width;
    }

    public double getHeight() {
        return height;
    }

    public double calculateArea() {
        return width * height;
    }

    public double calculatePerimeter() {
        return 2 * (width + height);
    }

    @Override
    public String toString() {
        return String.format("Rectangle{высота=%.2f, ширина=%.2f, площадь=%.2f, периметр=%.2f}",
                width, height, calculateArea(), calculatePerimeter());
    }
}
