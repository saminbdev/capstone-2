package com.pluralsight;

public class Chip {
    private String chipType;

    public Chip(String chipType) {
        this.chipType = chipType;
    }

    public double getPrice() {
        return 1.50;
    }

    @Override
    public String toString() {
        return chipType + " - $" + String.format("%.2f",getPrice());
    }
}
