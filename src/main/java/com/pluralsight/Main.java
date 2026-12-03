package com.pluralsight;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;
        while (running) {
            System.out.println("HOME\n" + "1) New Order\n" + "0) Exit\n" + "Enter your answer here: ");
            String choice = scanner.nextLine();
            switch (choice) {
                case "1":
                    System.out.println("Order coming up!");
                    break;
                case "0":
                    System.out.println("Bye, have a good day!");
                    running = false;
                    break;
                default:
                    System.out.println("Your choice is invalid. Please try again");
                    break;
            }

        }

        //       Drink drink1 = new Drink(Size.SMALL,"Lemonade");
        //      Drink drink2 = new Drink(Size.LARGE,"COLA");
        //       Chip chip1 = new Chip("BBQ");

        //      Order order = new Order();
        //       order.addDrink(drink1);
        //       order.addDrink(drink2);
        //       order.addChip(chip1);
        //      order.getTotal();
        //      System.out.println(order.getTotal());
        //  }

        Sandwich sandwich = new Sandwich(Size.MEDIUM);
        sandwich.addMeat(new Meat(MeatType.STEAK, true));
        sandwich.addMeat(new Meat(MeatType.SALAMI, false));
        System.out.println(sandwich.getPrice());


    }
}
