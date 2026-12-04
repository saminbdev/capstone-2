package com.pluralsight;

import java.util.ArrayList;

public class Sandwich {
    private Size size;
    private BreadType breadType;
    private ArrayList<Meat> meats = new ArrayList<>();
    private ArrayList<RegularTopping> regularToppings = new ArrayList<>();

    public Sandwich(Size size, BreadType breadType) {
        this.size = size;
        this.breadType = breadType;
    }

    public void addMeat(Meat meat) {
        for(Meat m : this.meats) {
            if (m.getMeatType() == meat.getMeatType()) {
                System.out.println("You already added: " + meat.getMeatType());
                return;
            }
        }
        this.meats.add(meat);
    }

    public void addRegularToppings(RegularTopping regularTopping) {
        if (!this.regularToppings.contains(regularTopping)) {
            this.regularToppings.add(regularTopping);
        } else {
            System.out.println("You already added: " + regularTopping);

        }
    }

    public double getPrice() {
        double total = 0;
        if (this.size == Size.SMALL) {
            total = 5.50;
        } else if (this.size == Size.MEDIUM) {
            total = 7.00;

        } else if (this.size == Size.LARGE) {
            total = 8.50;

        }
        for (Meat m : this.meats) {
            total += m.getPrice(this.size);
        }
        return total;
    }

    @Override
    public String toString() {
        return size + " " + breadType + " Sandwich " + meats + " " + regularToppings + " - $" + String.format("%.2f", getPrice());
    }
}




