Feature: Product sorting
  As a shopper
  I want to sort the product catalogue
  So that I can find products by name or price

  Background:
    Given the shopper is on the login page
    And the shopper logs in with the "standard" credentials

  @REQ-002 @regression
  Scenario Outline: Products can be sorted - <sort_option>
    When the shopper sorts the products by "<sort_option>"
    Then the products are listed in "<sort_option>" order

    @BRV-001
    Examples: Sort Products by Name (A-Z)
      | sort_option   |
      | Name (A to Z) |

    @BRV-002
    Examples: Sort Products by Name (Z-A)
      | sort_option   |
      | Name (Z to A) |

    @BRV-003
    Examples: Sort Products by Price (Low-High)
      | sort_option         |
      | Price (low to high) |

    @BRV-004
    Examples: Sort Products by Price (High-Low)
      | sort_option         |
      | Price (high to low) |
