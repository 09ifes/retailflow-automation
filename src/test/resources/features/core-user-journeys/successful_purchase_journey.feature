Feature: Successful purchase journey
  As a shopper
  I want to buy a product from sign-in to confirmation
  So that I receive confirmation that my order is complete

  Background:
    Given the shopper is on the login page
    And the shopper logs in with the "standard" credentials

  @REQ-001 @REQ-002 @REQ-003 @REQ-004 @REQ-005 @CUJ-001 @regression
  Scenario: Successful Product Purchase Journey
    When the shopper adds "Sauce Labs Backpack" to the cart
    And the shopper opens the cart
    Then the cart contains only these products
      | Sauce Labs Backpack |
    When the shopper goes to checkout
    And the shopper submits their checkout information
    Then the checkout overview page is displayed
    And the checkout overview lists only these products
      | Sauce Labs Backpack |
    When the shopper finishes the order
    Then the order confirmation is displayed
