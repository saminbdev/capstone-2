package com.pluralsight;

import java.util.ArrayList;


public class Order {
    private ArrayList<Drink> drinks = new ArrayList<>();
    private ArrayList<Chip> chips = new ArrayList<>();

    public void addDrink(Drink drink) {
        this.drinks.add(drink);
    }

    public void addChip(Chip chip) {
        this.chips.add(chip);
    }


    public double getTotal() {
        double total = 0;
        for (Drink d : this.drinks) {
            total += d.getPrice();
        }
        for (Chip c : this.chips) {
            total += c.getPrice();
        }
        return total;

    }


}
