package com.example.geometry.utils;

public class UnitConverter {

    public UnitConverter() { }

    public static double centimetersToMeters(double centimeters) {
        return centimeters / 100.0;
    }

    public static double metersToCentimeters(double meters) {
        return meters * 100.0;
    }
}
