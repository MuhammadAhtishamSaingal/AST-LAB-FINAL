
Feature: Verify cart amounts using money values

  @regression
  Scenario: Verify a product subtotal using money
    Given the customer has an empty shopping cart
    When the customer adds 2 "Notebook" to the cart
    Then the cart subtotal in money should be $10.00

  @regression
  Scenario: Verify a final cart total using money
    Given the customer has an empty shopping cart
    When the customer adds 1 "Backpack" to the cart
    Then the cart total in money should be $45.00
