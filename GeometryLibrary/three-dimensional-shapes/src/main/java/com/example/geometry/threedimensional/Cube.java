package com.example.geometry.threedimensional;

public class Cube {

    private double side;

    public Cube(double side) {
        if (side <= 0) {
            throw new IllegalArgumentException(
                    "The side of the cube must be greater than zero"
            );
        }

        this.side = side;
    }

    public double getSide() {
        return side;
    }

    public double getSurfaceArea() {
        return 6 * side * side;
    }

    public double getVolume() {
        return side * side * side;
    }

    @Override
    public String toString() {
        return "Куб (сторона = " + side + ")";
    }
}
