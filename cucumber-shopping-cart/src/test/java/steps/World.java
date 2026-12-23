
package steps;

import shop.Cart;

public class World {

    public Cart cart;
    public IllegalArgumentException caughtException;
    public String discountResult;

    public void reset() {
        cart = new Cart();
        caughtException = null;
        discountResult = null;
    }

    public void cleanup() {
        cart = null;
        caughtException = null;
        discountResult = null;
    }
}
