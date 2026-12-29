package main.java.tutorial19.exercise01supermarketoffers;

import java.util.ArrayList;
import java.util.Comparator;

public class SuperMarket {

    private ArrayList<YoghurtProduct> products;

    // Constructor
    public SuperMarket() {
        products = new ArrayList<>();
    }

    // Add a yoghurt product to the supermarket
    public void addProduct(YoghurtProduct product) {

        if (product == null) {
            throw new IllegalArgumentException("Product cannot be null.");
        }

        // Prevent duplicate product IDs
        for (YoghurtProduct p : products) {
            if (p.getProductID() == product.getProductID()) {
                throw new IllegalArgumentException("Product ID already exists.");
            }
        }

        products.add(product);
    }

    // Calculate the new price and remove the purchased product
    public double newPrice(int productID) {

        // Find the product being purchased
        YoghurtProduct selectedProduct = null;

        for (YoghurtProduct product : products) {

            if (product.getProductID() == productID) {
                selectedProduct = product;
                break;
            }
        }

        // Product does not exist
        if (selectedProduct == null) {
            return -1;
        }

        // Make a copy of the available products
        ArrayList<YoghurtProduct> sortedProducts =
                new ArrayList<>(products);

        // Sort products by expiry date
        sortedProducts.sort(
                Comparator.comparing(YoghurtProduct::getExpiryDate)
        );

        // Find the selected product's position
        int position = sortedProducts.indexOf(selectedProduct);

        // Calculate the discount
        double discount = 50 - (position * 5);

        // Do not allow a negative discount
        discount = Math.max(0, discount);

        // Calculate the new price
        double newPrice = selectedProduct.getOriginalPrice()
                * (1 - discount / 100.0);

        // Remove only the purchased product
        products.remove(selectedProduct);

        return newPrice;
    }

    // Display all available products
    public void displayProducts() {

        if (products.isEmpty()) {
            System.out.println("No products available.");
            return;
        }

        for (YoghurtProduct product : products) {
            System.out.println(product);
        }
    }

    // Return the number of available products
    public int getNumberOfProducts() {
        return products.size();
    }
}