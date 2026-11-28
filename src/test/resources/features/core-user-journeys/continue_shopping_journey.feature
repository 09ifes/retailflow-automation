Feature: Continue shopping journey
  As a shopper
  I want to return to the catalogue from my cart
  So that I can keep adding products before I check out

  Background:
    Given the shopper is on the login page
    And the shopper logs in with the "standard" credentials

  @REQ-001 @REQ-002 @REQ-003 @CUJ-002 @regression
  Scenario: Continue Shopping Journey
    When the shopper adds "Sauce Labs Backpack" to the cart
    And the shopper opens the cart
    Then the cart page is displayed
    When the shopper continues shopping
    Then the products page is displayed
    When the shopper adds "Sauce Labs Bike Light" to the cart
    Then the cart badge shows 2
    When the shopper opens the cart
    Then the cart contains only these products
      | Sauce Labs Backpack   |
      | Sauce Labs Bike Light |
