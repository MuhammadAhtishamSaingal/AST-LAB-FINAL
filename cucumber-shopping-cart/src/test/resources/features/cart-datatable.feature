
Feature: Add multiple shopping cart items using a DataTable

  @regression
  Scenario: Add multiple products with different quantities
    Given the customer has an empty shopping cart
    When the customer adds these items
      | item     | quantity |
      | Pen      | 3        |
      | Notebook | 2        |
      | Backpack | 1        |
    Then the cart should contain 3 "Pen"
    And the cart should contain 2 "Notebook"
    And the cart should contain 1 "Backpack"
    And the cart subtotal should be 56 dollars
