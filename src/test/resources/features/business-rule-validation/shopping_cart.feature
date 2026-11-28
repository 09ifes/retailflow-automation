Feature: Shopping cart
  As a shopper
  I want the cart to reflect the products I add and remove
  So that I always know what I am about to buy

  Background:
    Given the shopper is on the login page
    And the shopper logs in with the "standard" credentials

  @REQ-003 @BRV-005 @regression
  Scenario: Shopping Cart Badge Updates Correctly
    Then the cart badge is not displayed
    When the shopper adds "Sauce Labs Backpack" to the cart
    Then the cart badge shows 1
    When the shopper adds "Sauce Labs Bike Light" to the cart
    Then the cart badge shows 2
    When the shopper removes "Sauce Labs Backpack" from the product list
    Then the cart badge shows 1
    When the shopper removes "Sauce Labs Bike Light" from the product list
    Then the cart badge is not displayed

  @REQ-003 @BRV-006 @regression
  Scenario: Shopping Cart Contents Update Correctly
    When the shopper adds "Sauce Labs Backpack" to the cart
    And the shopper adds "Sauce Labs Bolt T-Shirt" to the cart
    And the shopper opens the cart
    Then the cart contains only these products
      | Sauce Labs Backpack     |
      | Sauce Labs Bolt T-Shirt |
    When the shopper removes "Sauce Labs Backpack" from the cart
    Then the cart contains only these products
      | Sauce Labs Bolt T-Shirt |
