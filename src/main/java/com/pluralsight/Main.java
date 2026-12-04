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
                    System.out.println("Starting new order!");
                    Order order = new Order();
                    boolean ordering = true;
                    while (ordering) {
                        System.out.println("ORDER:\n" + "1)Add Sandwich\n" + "2)Add Drink\n" + "3)Add Chips\n" + "4)Checking out\n" + "0)Cancel Order\n" + "Enter answer choice here: ");
                        String orderChoice = scanner.nextLine();
                        switch (orderChoice) {
                            case "1":
                                System.out.println("SIZE MENU:\n" + "1)4\n" + "2)8\n" + "3)12\n" + "Enter your size choice: ");
                                String sandwichChoice = scanner.nextLine();
                                Size sandwichSize = null;
                                switch (sandwichChoice) {
                                    case "1":
                                        sandwichSize = Size.SMALL;
                                        break;
                                    case "2":
                                        sandwichSize = Size.MEDIUM;
                                        break;
                                    case "3":
                                        sandwichSize = Size.LARGE;
                                        break;
                                    default:
                                        System.out.println("Invalid Size! Try Again!");
                                }
                                System.out.println("BREAD:\n" + "1)White\n" + "2)Wheat\n" + "3)Rye\n" + "4)Wrap\n" + "Enter your bread choice: ");
                                String breadChoice = scanner.nextLine();
                                BreadType breadType = null;
                                switch (breadChoice) {
                                    case "1":
                                        breadType = BreadType.WHITE;
                                        break;
                                    case "2":
                                        breadType = BreadType.WHEAT;
                                        break;
                                    case "3":
                                        breadType = BreadType.RYE;
                                        break;
                                    case "4":
                                        breadType = BreadType.WRAP;
                                        break;
                                    default:
                                        System.out.println("Invalid bread! Try Again!");
                                }
                                if (sandwichSize != null && breadType != null) {
                                    Sandwich sandwich = new Sandwich(sandwichSize, breadType);

                                    boolean addingMeats = true;
                                    while (addingMeats) {
                                        System.out.println("1)Steak\n" + "2)Ham\n" + "3)Salami\n" + "4)Roast Beef\n" + "5)Chicken\n" + "6)Bacon\n" + "0)Done\n" + "Enter your meat choice: ");
                                        String meatChoice = scanner.nextLine();
                                        MeatType meatType = null;
                                        switch (meatChoice) {
                                            case "1":
                                                meatType = MeatType.STEAK;
                                                break;
                                            case "2":
                                                meatType = MeatType.HAM;
                                                break;
                                            case "3":
                                                meatType = MeatType.SALAMI;
                                                break;
                                            case "4":
                                                meatType = MeatType.ROAST_BEEF;
                                                break;
                                            case "5":
                                                meatType = MeatType.CHICKEN;
                                                break;
                                            case "6":
                                                meatType = MeatType.BACON;
                                                break;
                                            case "0":
                                                addingMeats = false;
                                                break;
                                            default:
                                                System.out.println("Invalid Meat! Please try again!");
                                        }
                                        if (meatType != null) {
                                            System.out.println("Do you want extra meat? (y/n)");
                                            String extraMeat = scanner.nextLine();
                                            boolean extra = extraMeat.equalsIgnoreCase("y");
                                            sandwich.addMeat(new Meat(meatType, extra));
                                            System.out.println("Meat Added!");
                                        }
                                    }
                                    boolean addingToppings = true;
                                    while (addingToppings) {
                                        System.out.println("1)Lettuce\n" + "2)Peppers\n" + "3)Onions\n" + "4)Tomatoes\n" + "5)Jalapenos\n" + "6)Cucumbers\n" + "7)Pickles\n" + "8)Guacamole\n" + "9)Mushrooms\n" + "0)Done\n" + "Enter your topping choice: ");
                                        String toppingChoice = scanner.nextLine();
                                        RegularTopping topping = null;
                                        switch (toppingChoice) {
                                            case "1":
                                                topping = RegularTopping.LETTUCE;
                                                break;
                                            case "2":
                                                topping = RegularTopping.PEPPERS;
                                                break;
                                            case "3":
                                                topping = RegularTopping.ONIONS;
                                                break;
                                            case "4":
                                                topping = RegularTopping.TOMATOES;
                                                break;
                                            case "5":
                                                topping = RegularTopping.JALAPENOS;
                                                break;
                                            case "6":
                                                topping = RegularTopping.CUCUMBERS;
                                                break;
                                            case "7":
                                                topping = RegularTopping.PICKLES;
                                                break;
                                            case "8":
                                                topping = RegularTopping.GUACAMOLE;
                                                break;
                                            case "9":
                                                topping = RegularTopping.MUSHROOMS;
                                                break;
                                            case "0":
                                                addingToppings = false;
                                                break;
                                            default:
                                                System.out.println("Invalid topping! Try again!");
                                        }
                                        if (topping != null) {
                                            sandwich.addRegularToppings(topping);
                                        }
                                    }
                                    order.addSandwich(sandwich);
                                    System.out.println("Sandwich added!");
                                }
                                break;
                            case "2":
                                System.out.println("SIZE MENU:\n" + "1)SMALL\n" + "2)MEDIUM\n" + "3)LARGE\n" + "Enter your size choice: ");
                                String sizeChoice = scanner.nextLine();
                                Size size = null;
                                switch (sizeChoice) {
                                    case "1":
                                        size = Size.SMALL;
                                        break;
                                    case "2":
                                        size = Size.MEDIUM;
                                        break;
                                    case "3":
                                        size = Size.LARGE;
                                        break;
                                    default:
                                        System.out.println("Invalid Size! Try Again!");
                                        break;
                                }
                                if (size != null) {
                                    System.out.println("What flavor?");
                                    String flavor = scanner.nextLine();
                                    Drink drink = new Drink(size, flavor);
                                    order.addDrink(drink);
                                    System.out.println("Drink added!");
                                }
                                break;
                            case "3":
                                System.out.println("What kind of chips?");
                                String chipType = scanner.nextLine();
                                Chip chip = new Chip(chipType);
                                order.addChip(chip);
                                System.out.println("Chips added!");
                                break;

                            case "4":
                                if (order.isEmpty()) {
                                    System.out.println("Your order is empty! Add an item first.");
                                    break;
                            }
                                System.out.println("CHECKOUT:\n" + order.getOrderDetails());
                                System.out.println("1)Confirm\n" + "0)Cancel\n");
                                String confirmChoice = scanner.nextLine();
                                if (confirmChoice.equals("1")) {
                                    ReceiptWriter.saveReceipt(order);
                                    System.out.println("Order Confirmed! Receipt saved");
                                } else {
                                    System.out.println("Order Cancelled");
                                }
                                ordering = false;
                                break;
                            case "0":
                                System.out.println("Order Cancelled!");
                                ordering = false;
                                break;
                            default:
                                System.out.println("Invalid choice! Try Again!");
                        }
                    }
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

    }

}

