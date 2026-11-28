Feature: User session journey
  As a registered shopper
  I want to sign in and sign out of the platform
  So that protected functionality is only available during my session

  @REQ-001 @CUJ-003 @smoke @regression
  Scenario: User Session Journey
    Given the shopper is on the login page
    When the shopper logs in with the "standard" credentials
    Then the products page is displayed
    When the shopper logs out
    Then the login page is displayed
