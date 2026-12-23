
Feature: Shopping cart discounts and shipping
  As a customer
  I want to apply discount codes
  So that I can receive the correct discount and shipping charge

  Background:
    Given the customer has an empty shopping cart

  @regression
  Scenario Outline: Apply discount codes and calculate shipping
    When the customer adds products "<products>"
    And the customer applies discount code "<code>"
    Then the discount result should be "<result>"
    And the discounted subtotal should be <discountedSubtotal> dollars
    And the shipping charge should be <shipping> dollars

    Examples:
      | products                       | code    | result       | discountedSubtotal | shipping |
      | Backpack:1                     | SAVE10  | Applied      | 36                 | 5        |
      | Backpack:1,Notebook:2          | SAVE10  | Applied      | 45                 | 5        |
      | Backpack:1,Notebook:9,Pen:7    | SAVE20  | No discount  | 99                 | 0        |
      | Backpack:1,Headphones:1        | SAVE20  | Applied      | 80                 | 0        |
      | Backpack:1,Notebook:1,Pen:2    | NONE    | No discount  | 49                 | 5        |
      | Backpack:1,Notebook:2          | NONE    | No discount  | 50                 | 0        |
      | Backpack:1                     | INVALID | Invalid code | 40                 | 5        |
