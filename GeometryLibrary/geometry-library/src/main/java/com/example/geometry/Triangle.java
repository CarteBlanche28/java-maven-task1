package com.example.geometry;

public class Triangle {

    private double sideA;
    private double sideB;
    private double sideC;

    public Triangle(double sideA, double sideB, double sideC) {
        if (sideA <= 0 || sideB <= 0 || sideC <= 0) {
            throw new IllegalArgumentException(
                    "The sides of the triangle must be greater than zero"
            );
        }

        if (sideA + sideB <= sideC
                || sideA + sideC <= sideB
                || sideB + sideC <= sideA) {

            throw new IllegalArgumentException(
                    "Triangle cannot be constructed from the given sides"
            );
        }

        this.sideA = sideA;
        this.sideB = sideB;
        this.sideC = sideC;
    }

    public double getSideA() {
        return sideA;
    }

    public double getSideB() {
        return sideB;
    }

    public double getSideC() {
        return sideC;
    }

    public double getPerimeter() {
        return sideA + sideB + sideC;
    }

    public double getArea() {
        double p = getPerimeter() / 2;

        return Math.sqrt(
                p * (p - sideA)
                        * (p - sideB)
                        * (p - sideC)
        );
    }

    @Override
    public String toString() {
        return "Треугольник (стороны = "
                + sideA + ", "
                + sideB + ", "
                + sideC + ")";
    }
}
