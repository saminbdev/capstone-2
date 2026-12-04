package com.pluralsight;

public class Drink {
    private Size size;
    private String flavor;

    public Drink(Size size, String flavor) {
        this.size = size;
        this.flavor = flavor;
    }

    public double getPrice() {
        if (this.size == Size.SMALL) {
            return 2.00;
        } else if (this.size == Size.MEDIUM) {
            return 2.50;
        } else if (this.size == Size.LARGE) {
            return 3.00;
        } else {
            return 0;
        }
    }

    @Override
    public String toString() {
        return size + " " + flavor + " - $" + String.format("%.2f",getPrice());
    }
}
