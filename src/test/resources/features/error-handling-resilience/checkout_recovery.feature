Feature: Checkout recovery
  As a shopper who made a mistake at checkout
  I want to correct it and carry on
  So that a validation error does not cost me my order

  Background:
    Given the shopper is on the login page
    And the shopper logs in with the "standard" credentials
    And the shopper adds "Sauce Labs Backpack" to the cart
    And the shopper opens the cart
    And the shopper goes to checkout

  @REQ-004 @EHR-003 @regression
  Scenario: Recovery Following Validation Errors
    When the shopper submits the checkout information without the "first name"
    Then the checkout error "first_name_required" is displayed
    When the shopper submits their checkout information
    Then the checkout overview page is displayed
    And the checkout overview lists only these products
      | Sauce Labs Backpack |
