package com.example.app;

import com.example.geometry.Circle;
import com.example.geometry.Rectangle;
import com.example.geometry.Triangle;
import com.example.geometry.utils.UnitConverter;
import com.example.geometry.threedimensional.Cube;
import com.example.geometry.threedimensional.Sphere;

public class Main {

    public static void main(String[] args) {

        Circle circle = new Circle(5);
        Rectangle rectangle = new Rectangle(10, 5);
        Triangle triangle = new Triangle(3, 4, 5);

        System.out.println(circle);
        System.out.printf("Площадь: %.2f%n", circle.getArea());
        System.out.printf("Периметр: %.2f%n", circle.getPerimeter());
        System.out.println();

        System.out.println(rectangle);
        System.out.printf("Площадь: %.2f%n", rectangle.getArea());
        System.out.printf("Периметр: %.2f%n", rectangle.getPerimeter());
        System.out.println();

        System.out.println(triangle);
        System.out.printf("Площадь: %.2f%n", triangle.getArea());
        System.out.printf("Периметр: %.2f%n", triangle.getPerimeter());
        System.out.println();


        double centimeters = 250;
        double meters = UnitConverter.centimetersToMeters(centimeters);
        System.out.println(centimeters + " см = " + meters + " м");
        System.out.println();


        Cube cube = new Cube(4);
        Sphere sphere = new Sphere(3);

        System.out.println(cube);
        System.out.printf("Площадь поверхности: %.2f%n", cube.getSurfaceArea());
        System.out.printf("Объём: %.2f%n", cube.getVolume());
        System.out.println();

        System.out.println(sphere);
        System.out.printf("Площадь поверхности: %.2f%n", sphere.getSurfaceArea());
        System.out.printf("Объём: %.2f%n", sphere.getVolume());
    }
}
