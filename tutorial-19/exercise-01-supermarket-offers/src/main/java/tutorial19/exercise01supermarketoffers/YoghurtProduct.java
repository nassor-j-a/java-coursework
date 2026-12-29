package main.java.tutorial19.exercise01supermarketoffers;

import java.time.LocalDate;

public class YoghurtProduct {

    private int productID;
    private double originalPrice;
    private LocalDate expiryDate;

    // Constructor
    public YoghurtProduct(int productID, double originalPrice, LocalDate expiryDate) {

        if (originalPrice < 0) {
            throw new IllegalArgumentException("Price cannot be negative.");
        }

        if (expiryDate == null) {
            throw new IllegalArgumentException("Expiry date cannot be null.");
        }

        this.productID = productID;
        this.originalPrice = originalPrice;
        this.expiryDate = expiryDate;
    }

    // Getters
    public int getProductID() {
        return productID;
    }

    public double getOriginalPrice() {
        return originalPrice;
    }

    public LocalDate getExpiryDate() {
        return expiryDate;
    }

    // Display product details
    @Override
    public String toString() {
        return "Product ID: " + productID
                + ", Original Price: " + String.format("%.2f", originalPrice)
                + ", Expiry Date: " + expiryDate;
    }
}