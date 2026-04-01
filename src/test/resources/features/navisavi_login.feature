Feature: Navisavi Travel Login Functionality

  @valid
  Scenario: Successful login with valid credentials
    Given the user is on the Navisavi login page
    When the user enters "valid" credentials
    And the user clicks the submit button
    Then the user should be logged in successfully

  @invalid
  Scenario: Login with invalid credentials
    Given the user is on the Navisavi login page
    When the user enters "invalid" credentials
    And the user clicks the submit button
    Then a login error message should be displayed

  @empty
  Scenario: Login with empty fields
    Given the user is on the Navisavi login page
    When the user clicks the submit button
    Then a validation error should be displayed

  @navigation
  Scenario: Navigate to Register page
    Given the user is on the Navisavi login page
    When the user clicks on the Register link
    Then the user should be on the Register page

  @navigation
  Scenario: Navigate to Forgot Password page
    Given the user is on the Navisavi login page
    When the user clicks on the Forgot Password link
    Then the user should be on the Reset Password page
