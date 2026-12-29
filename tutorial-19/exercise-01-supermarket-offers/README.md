# Exercise 6-1 – Supermarket Offers

## Description

This exercise implements a supermarket yoghurt offer system.

The discount depends on the expiry date of each product. Products with earlier expiry dates receive higher discounts.

The first product receives a 50% discount. Each subsequent product receives a discount 5 percentage points lower.

## Project Structure

```text
exercise-01-supermarket-offers/
├── README.md
└── src/main/java/tutorial19/exercise01supermarketoffers/
    ├── YoghurtProduct.java
    ├── SuperMarket.java
    └── Main.java
```

## Classes

### YoghurtProduct

Represents an individual yoghurt product.

Attributes:

- `productID`: unique product identifier.
- `originalPrice`: original selling price.
- `expiryDate`: product expiry date.

Uses Java's `LocalDate` class to represent expiry dates.

### SuperMarket

Maintains an `ArrayList<YoghurtProduct>` containing the available products.

Methods:

- `addProduct(YoghurtProduct product)`: adds a product and prevents duplicate IDs.
- `newPrice(int productID)`: calculates the discounted price and removes the purchased product.
- `displayProducts()`: displays the remaining inventory.
- `getNumberOfProducts()`: returns the number of available products.

## Discount Calculation

Products are sorted by expiry date, from earliest to latest.

The discount is calculated using:

```java
discount = 50 - (position * 5);
```

The position starts at zero.

The discount is capped at 0% to prevent a negative discount.

The new price is calculated using:

```java
newPrice = originalPrice * (1 - discount / 100.0);
```

Products with identical expiry dates retain their insertion order.

## Purchase Behaviour

When `newPrice(productID)` is called:

1. The supermarket searches for the requested product.
2. If the product does not exist, the method returns `-1`.
3. The available products are copied and sorted by expiry date.
4. The requested product's position determines its discount.
5. The new price is calculated.
6. Only the purchased product is removed from the supermarket.

Discounts are recalculated using the remaining inventory for subsequent purchases.

## Complexity Analysis

| Operation | Time Complexity |
|---|---|
| `addProduct()` | O(n) |
| Product search | O(n) |
| Sorting | O(n log n) |
| Position search | O(n) |
| Product removal | O(n) |
| `newPrice()` | O(n log n) |
| `getNumberOfProducts()` | O(1) |

**Auxiliary Space:** O(n), for the temporary sorted product list.

## Compile and Run

From the exercise directory:

```bash
javac -d out src/main/java/tutorial19/exercise01supermarketoffers/*.java
java -cp out tutorial19.exercise01supermarketoffers.Main
```

## Testing

The test driver demonstrates:

- Adding products in an unsorted order.
- Sorting products by expiry date.
- Applying different discounts.
- Removing purchased products.
- Recalculating discounts after purchases.
- Returning `-1` when a product ID is not found.
- Displaying the remaining inventory.