@ui @forgotPassword
Feature: forgot password tests

  Background:
    * user clicks on welcome page Login button

  Scenario: Reset password with exiting driver
    When user clicks on forgot password link
    And user fills in existing user in forgot password field
    And user clicks on send me reset link button
    Then reset password message was sent successfully

  Scenario: Go to home page after successful reset password
    When user clicks on forgot password link
    And user fills in existing user in forgot password field
    And user clicks on send me reset link button
    And user clicks on the go back to home page link
    Then toast message:"Welcome to Notes App" is visible

  Scenario: Reset password with empty email
    When user clicks on forgot password link
    And user clicks on send me reset link button
    Then toast message:"mail address is required" is visible

  Scenario: Reset password with non user email
    When user clicks on forgot password link
    And user fills in non existing user in forgot password field
    And user clicks on send me reset link button
    Then toast message:"No account found with the given email address" is visible

  Scenario: Go back to login page from reset password page
    When user clicks on forgot password link
    And user clicks on the go back to home page link
    Then toast message:"Password" is visible
    Then toast message:"Don't have an account?" is visible

  Scenario: API Generates reset password link
    When API generates reset password link
    Then API reset password link was generated successfully

  Scenario: API verify reset password token (not working - need actual code from mail
    When API verify reset password token
    Then API verify reset password token was generated successfully



