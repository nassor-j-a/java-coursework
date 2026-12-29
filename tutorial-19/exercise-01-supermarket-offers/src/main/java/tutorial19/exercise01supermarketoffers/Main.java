package main.java.tutorial19.exercise01supermarketoffers;

import java.time.LocalDate;
import java.util.Locale;

public class Main {

    public static void main(String[] args) {

        SuperMarket supermarket = new SuperMarket();

        // Add products in an unsorted order
        supermarket.addProduct(
                new YoghurtProduct(101, 100.00,
                        LocalDate.of(2027, 1, 10))
        );

        supermarket.addProduct(
                new YoghurtProduct(102, 80.00,
                        LocalDate.of(2027, 1, 5))
        );

        supermarket.addProduct(
                new YoghurtProduct(103, 120.00,
                        LocalDate.of(2027, 1, 15))
        );

        supermarket.addProduct(
                new YoghurtProduct(104, 60.00,
                        LocalDate.of(2027, 1, 8))
        );

        // Display the original inventory
        System.out.println("INITIAL INVENTORY");
        supermarket.displayProducts();

        System.out.println("\nAvailable products: "
                + supermarket.getNumberOfProducts());

        // Purchase product 104
        System.out.println("\nPURCHASE PRODUCT 104");

        double price1 = supermarket.newPrice(104);

        System.out.printf(Locale.US,
                "New price: %.2f%n", price1);

        System.out.println("\nRemaining inventory:");
        supermarket.displayProducts();

        // Purchase product 101
        System.out.println("\nPURCHASE PRODUCT 101");

        double price2 = supermarket.newPrice(101);

        System.out.printf(Locale.US,
                "New price: %.2f%n", price2);

        System.out.println("\nRemaining inventory:");
        supermarket.displayProducts();

        // Try to purchase a product that does not exist
        System.out.println("\nPURCHASE PRODUCT 999");

        double price3 = supermarket.newPrice(999);

        System.out.println("Returned value: " + price3);

        // Purchase product 102
        System.out.println("\nPURCHASE PRODUCT 102");

        double price4 = supermarket.newPrice(102);

        System.out.printf(Locale.US,
                "New price: %.2f%n", price4);

        System.out.println("\nFINAL INVENTORY");
        supermarket.displayProducts();

        System.out.println("\nAvailable products: "
                + supermarket.getNumberOfProducts());
    }
}