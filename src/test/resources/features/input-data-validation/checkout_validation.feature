Feature: Checkout validation
  As the platform
  I want to reject checkout details that are incomplete
  So that every order has complete delivery information

  Background:
    Given the shopper is on the login page
    And the shopper logs in with the "standard" credentials
    And the shopper adds "Sauce Labs Backpack" to the cart
    And the shopper opens the cart
    And the shopper goes to checkout

  @REQ-004 @regression
  Scenario Outline: Checkout is refused with a missing field - <missing_field>
    When the shopper submits the checkout information without the "<missing_field>"
    Then the checkout error "<message_key>" is displayed
    And the checkout information page is displayed

    @IDV-002
    Examples: Checkout without First Name
      | missing_field | message_key         |
      | first name    | first_name_required |

    @IDV-003
    Examples: Checkout without Last Name
      | missing_field | message_key        |
      | last name     | last_name_required |

    @IDV-004
    Examples: Checkout without Postal Code
      | missing_field | message_key          |
      | postal code   | postal_code_required |
