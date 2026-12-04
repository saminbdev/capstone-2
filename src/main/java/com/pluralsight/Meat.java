package com.pluralsight;

public class Meat {
    private MeatType meatType;
    private boolean extra;

    public Meat(MeatType meatType, boolean extra) {
        this.meatType = meatType;
        this.extra = extra;
    }

    public MeatType getMeatType() {
        return meatType;
    }

    public boolean isExtra() {
        return extra;
    }

    public double getPrice(Size size) {
        double total = 0;
        if (size == Size.SMALL) {
            total = 1.00;
            if (this.extra) {
                total += 0.50;
            }
        } else if (size == Size.MEDIUM) {
            total = 2.00;
            if (this.extra) {
                total += 1.00;
            }
        } else if (size == Size.LARGE) {
            total = 3.00;
            if (this.extra) {
                total += 1.50;
            }

        }
        return total;
    }

    @Override
    public String toString() {
        if (extra) {
            return meatType + "(extra";
        }
        return meatType + " (extra)";
    }
}
