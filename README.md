# Capstone 2 - Sandwich Shop POS

A command line point-of-sale app for a custom sandwich shop. You can build a sandwich, add drinks and chips, check out, and save a receipt.

## Features
- Build a sandwich: size (4", 8", 12") and bread (white, wheat, rye, wrap)
- Add meats, with the option for extra meat
- Add free regular toppings (no duplicates)
- Add drinks (small, medium, large) with a flavor
- Add chips
- Checkout shows every item and the total
- Confirm saves a receipt, cancel throws the order away

## How to Run
1. Open the project in IntelliJ IDEA.
2. Open `Main.java` in `src/main/java/com/pluralsight`.
3. Click Run next to `main`.

## Menus
- **Home:** 1) New Order, 0) Exit
- **Order:** 1) Add Sandwich, 2) Add Drink, 3) Add Chips, 4) Checkout, 0) Cancel Order
- **Add Sandwich:** size → bread → meats (extra y/n) → toppings
- **Checkout:** 1) Confirm, 0) Cancel

## Receipts
When an order is confirmed, a receipt is saved in the `receipts` folder. The file is named by the date and time of the order:

```
receipts/20261204-072300.txt
```

## Code I'm Proud Of

### The menu
The code I'm most proud of is the menu, and breaking down each choice into cases. Here's how a meat gets picked:

```java
switch (meatChoice) {
    case "1":
        meatType = MeatType.STEAK;
        break;
    case "2":
        meatType = MeatType.HAM;
        break;
    ...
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
}
```

Every menu (size, bread, meats, toppings, drinks) works the same way: print the choices, read the answer, and a switch picks the right one. The one I almost missed was `BreadType`. I forgot I had it and had to add it at the last second.

## Project Progress
| Date | What I did |
|------|------------|
| Dec 1 | Created the repo, built the home screen, and added the Size and BreadType enums, Drink, Chip, and Order |
| Dec 2 | Made my first branch and built the MeatType and RegularTopping enums, Meat, and Sandwich |
| Dec 3 | Added sandwiches to Order, built the order screen and the Add Drink, Add Chips, and Add Sandwich screens |
| Dec 3 | Added checkout with order details, confirm/cancel, and the receipt file |
| Dec 4 | Added the toppings screen, bread choice, and the README |

## What Went Well
- I had a proper structure, with each class handling its own job
- I practiced the skills I lacked before building the real thing
- I refused to give up, especially when I was stuck
- I asked my classmates for help

## What I Can Do Better
- Keep practicing coding every day like there's a capstone to do, since I saw my coding progress faster when I did

## What's Next
- Add cheese (with extra cheese), sauces, and a toasted option
- Make sure an order with no sandwich has a drink or chips
- Move each screen into its own method so `Main` is shorter

## Class Diagram
![img_1.png](img_1.png)
### How the Classes Connect

| Line | Meaning |
|---|---|
| Diamond (◇──) | "Has a list of": the class with the diamond holds an `ArrayList` of the other class |
| Solid arrow (──▶) | "Has a field of": the class stores one of the other class or enum as a field |
| Dashed arrow (- - ▶) | "Uses": the class calls the other class or takes it as a parameter, but doesn't store it |

**Diamonds (has a list of)**
- **Order ◇ Sandwich, Drink, Chip**: an order holds lists of each item type. `getTotal()` loops through all three lists to add up the price.
- **Sandwich ◇ Meat**: a sandwich can have more than one meat (`ArrayList<Meat>`).
- **Sandwich ◇ RegularTopping**: a sandwich can have more than one topping (`ArrayList<RegularTopping>`). Duplicate toppings are blocked.

**Solid arrows (has a field of)**
- **Main → Order**: Main creates one `Order` and keeps adding items to it while the customer orders.
- **Sandwich → BreadType**: each sandwich has one bread type.
- **Sandwich → Size** and **Drink → Size**: each one stores its size, which sets its price.
- **Meat → MeatType**: each meat stores which kind of meat it is.

**Dashed arrows (uses)**
- **Main - -> ReceiptWriter**: at checkout, Main calls the static method `ReceiptWriter.saveReceipt(order)`.
- **ReceiptWriter - -> Order**: `saveReceipt()` takes the order as a parameter and writes `getOrderDetails()` to a text file.
- **Meat - -> Size**: Meat doesn't store a size. The size is passed into `getPrice(Size size)`, because the meat price depends on the sandwich size.

**Design idea:** each class prices itself. Meat prices itself by size, Sandwich adds up its bread and meats, and Order adds up every item. The enums keep menu choices fixed, so only valid options can be picked.
