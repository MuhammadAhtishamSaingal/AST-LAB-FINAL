
package shop;

import java.util.HashMap;
import java.util.Map;

public class Cart {

    private final Map<String, Integer> items = new HashMap<>();

    private static final Map<String, Double> PRICES = Map.of(
        "Pen", 2.0,
        "Notebook", 5.0,
        "Backpack", 40.0,
        "Headphones", 60.0
    );

    private String discountCode = "";

    // Get quantity of a particular product
    public int getQuantity(String product) {
        return items.getOrDefault(product, 0);
    }

    // Add an item to the cart
    public void addItem(String product, int quantity) {

        if (quantity < 1) {
            throw new IllegalArgumentException(
                "Quantity must be at least 1"
            );
        }

        if (!PRICES.containsKey(product)) {
            throw new IllegalArgumentException(
                "Invalid product"
            );
        }

        int currentQuantity = getQuantity(product);
        int newQuantity = currentQuantity + quantity;

        if (newQuantity > 10) {
            throw new IllegalArgumentException(
                "Maximum 10 units allowed per item"
            );
        }

        items.put(product, newQuantity);
    }

    // Remove an item from the cart
    public void removeItem(String product) {
        items.remove(product);
    }

    // Check if cart is empty
    public boolean isEmpty() {
        return items.isEmpty();
    }

    // Calculate subtotal
    public double getSubtotal() {

        double subtotal = 0;

        for (Map.Entry<String, Integer> entry : items.entrySet()) {
            double price = PRICES.get(entry.getKey());
            subtotal += price * entry.getValue();
        }

        return subtotal;
    }

    // Apply discount code
    public void applyDiscount(String code) {

        if (!code.equals("SAVE10") && !code.equals("SAVE20")) {
            throw new IllegalArgumentException("Invalid code");
        }

        discountCode = code;
    }

    // Calculate discount amount
    public double getDiscount() {

        double subtotal = getSubtotal();

        if (discountCode.equals("SAVE10")) {
            return subtotal * 0.10;
        }

        if (discountCode.equals("SAVE20") && subtotal >= 100) {
            return subtotal * 0.20;
        }

        return 0;
    }

    // Calculate subtotal after discount
    public double getDiscountedSubtotal() {
        return getSubtotal() - getDiscount();
    }

    // Calculate shipping charges
    public double getShipping() {

        if (items.isEmpty()) {
            return 0;
        }

        if (getDiscountedSubtotal() >= 50) {
            return 0;
        }

        return 5;
    }

    // Calculate final total
    public double getTotal() {
        if (items.isEmpty()) {
            return 0;
        }

        return getDiscountedSubtotal() + getShipping();
    }
}
