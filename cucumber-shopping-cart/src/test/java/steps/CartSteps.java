
package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.java.ParameterType;
import io.cucumber.datatable.DataTable;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class CartSteps {

    private final World world;

    // PicoContainer injects the shared World object
    public CartSteps(World world) {
        this.world = world;
    }

    // ========================================
    // TASK 1: BASIC SHOPPING CART STEPS
    // ========================================

    @Given("the customer has an empty shopping cart")
    public void createEmptyCart() {
        assertNotNull(
            world.cart,
            "Cart should be initialized by the Before hook"
        );

        assertTrue(world.cart.isEmpty());
    }

    @When("the customer adds {int} {string} to the cart")
    public void addItem(int quantity, String item) {
        world.cart.addItem(item, quantity);
    }

    @Then("the cart should contain {int} {string}")
    public void checkItemQuantity(int quantity, String item) {
        assertEquals(
            quantity,
            world.cart.getQuantity(item)
        );
    }

    @When("the customer removes {string} from the cart")
    public void removeItem(String product) {
        world.cart.removeItem(product);
    }

    @Then("the cart should not contain {string}")
    public void verifyItemRemoved(String product) {
        assertEquals(
            0,
            world.cart.getQuantity(product)
        );
    }

    @Then("the cart total should be {int} dollars")
    public void checkCartTotal(int expectedTotal) {
        assertEquals(
            expectedTotal,
            world.cart.getTotal(),
            0.001
        );
    }

    @Then("the cart subtotal should be {int} dollars")
    public void checkCartSubtotal(int expectedSubtotal) {
        assertEquals(
            expectedSubtotal,
            world.cart.getSubtotal(),
            0.001
        );
    }

    @Then("the shipping charge should be {int} dollars")
    public void checkShipping(int expectedShipping) {
        assertEquals(
            expectedShipping,
            world.cart.getShipping(),
            0.001
        );
    }

    @Then("the cart should not be empty")
    public void verifyCartIsNotEmpty() {
        assertFalse(world.cart.isEmpty());
    }

    // ========================================
    // TASK 1E: NEGATIVE TESTING
    // ========================================

    @When("the customer tries to add {int} {string} to the cart")
    public void tryToAddItem(int quantity, String product) {

        world.caughtException = null;

        try {
            world.cart.addItem(product, quantity);
        } catch (IllegalArgumentException exception) {
            world.caughtException = exception;
        }
    }

    @Then("the error message should be {string}")
    public void verifyErrorMessage(String expectedMessage) {

        assertNotNull(
            world.caughtException,
            "Expected an exception, but no exception was thrown"
        );

        assertEquals(
            expectedMessage,
            world.caughtException.getMessage()
        );
    }

    // ========================================
    // TASK 2A: SCENARIO OUTLINE
    // ========================================

    @When("the customer adds products {string}")
    public void addMultipleProducts(String products) {

        String[] entries = products.split(",");

        for (String entry : entries) {

            String[] parts = entry.trim().split(":");

            if (parts.length != 2) {
                throw new IllegalArgumentException(
                    "Invalid product format: " + entry
                );
            }

            String product = parts[0].trim();
            int quantity = Integer.parseInt(
                parts[1].trim()
            );

            world.cart.addItem(product, quantity);
        }
    }

    @When("the customer applies discount code {string}")
    public void applyDiscountCode(String code) {

        world.discountResult = null;
        world.caughtException = null;

        if (code.equals("NONE")) {
            world.discountResult = "No discount";
            return;
        }

        try {
            world.cart.applyDiscount(code);

            if (code.equals("SAVE20")
                    && world.cart.getSubtotal() < 100) {

                world.discountResult = "No discount";

            } else {

                world.discountResult = "Applied";
            }

        } catch (IllegalArgumentException exception) {

            world.caughtException = exception;
            world.discountResult = exception.getMessage();
        }
    }

    @Then("the discount result should be {string}")
    public void verifyDiscountResult(String expectedResult) {
        assertEquals(
            expectedResult,
            world.discountResult
        );
    }

    @Then("the discounted subtotal should be {int} dollars")
    public void checkDiscountedSubtotal(int expectedSubtotal) {
        assertEquals(
            expectedSubtotal,
            world.cart.getDiscountedSubtotal(),
            0.001
        );
    }

    // ========================================
    // TASK 2B: DATATABLE USING asMaps()
    // ========================================

    @When("the customer adds these items")
    public void addItemsFromDataTable(DataTable dataTable) {

        for (Map<String, String> row : dataTable.asMaps()) {

            String item = row.get("item");
            int quantity = Integer.parseInt(
                row.get("quantity")
            );

            world.cart.addItem(item, quantity);
        }
    }

    // ========================================
    // TASK 2C: CUSTOM PARAMETER TYPE
    // ========================================

    @ParameterType("\\$[0-9]+\\.[0-9]{2}")
    public Double money(String amount) {
        return Double.parseDouble(
            amount.substring(1)
        );
    }

    @Then("the cart subtotal in money should be {money}")
    public void verifyMoneySubtotal(Double expected) {
        assertEquals(
            expected,
            world.cart.getSubtotal(),
            0.001
        );
    }

    @Then("the cart total in money should be {money}")
    public void verifyMoneyTotal(Double expected) {
        assertEquals(
            expected,
            world.cart.getTotal(),
            0.001
        );
    }
}
