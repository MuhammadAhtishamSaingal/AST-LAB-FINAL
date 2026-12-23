
Feature: Shopping Cart Functionality
  As a customer
  I want to add and remove products from my shopping cart
  So that I can calculate the correct subtotal, shipping and total

  @smoke
  Scenario: Add one item to an empty cart
    Given the customer has an empty shopping cart
    When the customer adds 1 "Pen" to the cart
    Then the cart should contain 1 "Pen"

  Scenario: Combine quantities for the same item
    Given the customer has an empty shopping cart
    When the customer adds 2 "Pen" to the cart
    And the customer adds 3 "Pen" to the cart
    Then the cart should contain 5 "Pen"

  Scenario: Remove an item from the cart
    Given the customer has an empty shopping cart
    When the customer adds 1 "Notebook" to the cart
    And the customer removes "Notebook" from the cart
    Then the cart should not contain "Notebook"

  @smoke
  Scenario: Check the total of an empty cart
    Given the customer has an empty shopping cart
    Then the cart total should be 0 dollars

  Scenario: Calculate the subtotal of mixed items
    Given the customer has an empty shopping cart
    When the customer adds 2 "Pen" to the cart
    And the customer adds 1 "Notebook" to the cart
    Then the cart subtotal should be 9 dollars

  Scenario: Charge shipping below the free shipping threshold
    Given the customer has an empty shopping cart
    When the customer adds 1 "Backpack" to the cart
    Then the shipping charge should be 5 dollars

  @smoke
  Scenario: Provide free shipping at the threshold
    Given the customer has an empty shopping cart
    When the customer adds 1 "Headphones" to the cart
    Then the shipping charge should be 0 dollars
    But the cart should not be empty

  @negative
  Scenario: Reject zero quantity
    Given the customer has an empty shopping cart
    When the customer tries to add 0 "Pen" to the cart
    Then the error message should be "Quantity must be at least 1"
    And the cart should not contain "Pen"

  @negative
  Scenario: Reject more than ten units of a product
    Given the customer has an empty shopping cart
    When the customer adds 10 "Pen" to the cart
    And the customer tries to add 1 "Pen" to the cart
    Then the error message should be "Maximum 10 units allowed per item"
    And the cart should contain 10 "Pen"

  @negative
  Scenario: Removed product must not remain in the cart
    Given the customer has an empty shopping cart
    When the customer adds 1 "Notebook" to the cart
    And the customer removes "Notebook" from the cart
    Then the cart should not contain "Notebook"
    And the cart subtotal should be 0 dollars
