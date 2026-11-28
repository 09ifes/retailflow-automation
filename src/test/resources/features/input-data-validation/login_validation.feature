Feature: Login validation
  As a shopper who cannot sign in
  I want my login to be refused with a clear message
  So that I understand what to correct

  @REQ-001 @regression
  Scenario Outline: Login is refused with a clear error - <case>
    Given the shopper is on the login page
    When the shopper submits the login form with username "<username>" and password "<password>"
    Then the login error "<message_key>" is displayed
    And the login page is displayed

    @IDV-001
    Examples: Login with Invalid Credentials
      | case                | username      | password       | message_key         |
      | invalid credentials | standard_user | wrong_password | invalid_credentials |

    @EHR-001
    Examples: Locked User Login Attempt
      | case            | username        | password     | message_key     |
      | locked-out user | locked_out_user | secret_sauce | locked_out_user |

    @EHR-002
    Examples: Authentication Error Messaging
      | case             | username      | password     | message_key       |
      | missing username |               | secret_sauce | username_required |
      | missing password | standard_user |              | password_required |
      | no credentials   |               |              | username_required |
