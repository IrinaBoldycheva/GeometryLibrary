package com.geometry.utils;

import com.geometry.shapes.Circle;
import com.geometry.shapes.Rectangle;
import com.geometry.shapes.Triangle;

public class GeometryUtils {
    // Преобразование единиц измерения
    public static double cmToMeters(double cm) {
        return cm / 100.0;
    }

    public static double metersToCm(double meters) {
        return meters * 100.0;
    }

    // Сравнение фигур
    public static boolean isSquare(Rectangle rectangle) {
        return rectangle.getWidth() == rectangle.getHeight();
    }

    public static boolean isLarger(Circle circle, Rectangle rectangle) {
        return circle.calculateArea() > rectangle.calculateArea();
    }

    // Форматирование
    public static String formatArea(Circle circle) {
        return String.format("%.2f", circle.calculateArea());
    }

    public static String formatArea(Rectangle rectangle) {
        return String.format("%.2f", rectangle.calculateArea());
    }

    // НОВЫЕ МЕТОДЫ

    // Сравнение двух фигур по площади
    public static int compareByArea(Circle c1, Circle c2) {
        return Double.compare(c1.calculateArea(), c2.calculateArea());
    }

    public static int compareByArea(Rectangle r1, Rectangle r2) {
        return Double.compare(r1.calculateArea(), r2.calculateArea());
    }
}
