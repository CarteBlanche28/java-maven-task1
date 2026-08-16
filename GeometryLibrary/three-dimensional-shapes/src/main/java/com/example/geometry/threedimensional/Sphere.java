package com.example.geometry.threedimensional;

public class Sphere {

    private double radius;

    public Sphere(double radius) {
        if (radius <= 0) {
            throw new IllegalArgumentException(
                    "Radius of the sphere must be greater than zero"
            );
        }

        this.radius = radius;
    }

    public double getRadius() {
        return radius;
    }

    public double getSurfaceArea() {
        return 4 * Math.PI * radius * radius;
    }

    public double getVolume() {
        return (4.0 / 3.0)
                * Math.PI
                * radius
                * radius
                * radius;
    }

    @Override
    public String toString() {
        return "Сфера (радиус = " + radius + ")";
    }
}
