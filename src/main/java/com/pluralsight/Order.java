package com.pluralsight;

import java.util.ArrayList;


public class Order {
    private ArrayList<Drink> drinks = new ArrayList<>();
    private ArrayList<Chip> chips = new ArrayList<>();
    private ArrayList<Sandwich> sandwiches = new ArrayList<>();

    public void addDrink(Drink drink) {
        this.drinks.add(drink);
    }

    public void addChip(Chip chip) {
        this.chips.add(chip);
    }

    public void addSandwich(Sandwich sandwich) {
        this.sandwiches.add(sandwich);
    }

    public boolean isEmpty () {
        return sandwiches.isEmpty() && drinks.isEmpty() && chips.isEmpty();
    }

    public double getTotal() {
        double total = 0;
        for (Drink d : this.drinks) {
            total += d.getPrice();
        }
        for (Chip c : this.chips) {
            total += c.getPrice();
        }
        for (Sandwich s : this.sandwiches) {
            total += s.getPrice();
        }
        return total;
    }

    public String getOrderDetails() {
        String details = "";
        for (Sandwich s : this.sandwiches) {
            details += s + "\n";
        }
        for (Drink d : this.drinks) {
            details += d + "\n";
        }
        for (Chip c : this.chips) {
            details += c + "\n";
        }
        details += "TOTAL: $" + String.format("%.2f",getTotal());
        return details;

    }
}
