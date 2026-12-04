@ui @register
Feature: Register page tests

  Background:
    Given user clicks on welcome page Login button

  Scenario Outline: Register with missing field-check fields validation
    When user clicks on create a free account link
    When user fills in random email
    And user fills in password: "<password>"
    And user fills in confirm password: "<confirm password>"
    And user fills in user name: "<user name>"
    And user clicks on register button
    Then toast message:"<error>" is visible
    Examples:
      | password  | confirm password | user name | error                        |
      | Aa123456! | Aa123456!        |           | User name is required        |
      |           | Aa123456!        | ran cohen | Password is required         |
      | Aa123456! |                  | ran cohen | Confirm Password is required |
      | Aa123456! | Bb123456!        | ran cohen | Passwords don't match!       |

  Scenario Outline: Register with missing email
    When user clicks on create a free account link
    When user fills in email: ""
    And user fills in password: "<password>"
    And user fills in confirm password: "<confirm password>"
    And user fills in user name: "<user name>"
    And user clicks on register button
    Then toast message:"<error>" is visible
    Examples:
      | password  | confirm password | user name | error                     |
      | Aa123456! | Aa123456!        | ran cohen | Email address is required |

  Scenario Outline: Register with an existing driver
    When user clicks on create a free account link
    When user fills in authenticated user email
    And user fills in password: "<password>"
    And user fills in confirm password: "<confirm password>"
    And user fills in user name: "<user name>"
    And user clicks on register button
    Then toast message:"<error>" is visible
    Examples:
      | password  | confirm password | user name | error                                                 |
      | Aa123456! | Aa123456!        | dan uki   | An account already exists with the same email address |

  Scenario: Registration success
    When user clicks on create a free account link
    And user fills in random email
    And user fills in password: "Aa123456!"
    And user fills in confirm password: "Aa123456!"
    And user fills in user name: "dan xom"
    And user clicks on register button
    Then toast message:"User account created successfully" is visible

  Scenario: Go back to login page after successful registration
    When user clicks on create a free account link
    And user fills in random email
    And user fills in password: "Aa123456!"
    And user fills in confirm password: "Aa123456!"
    And user fills in user name: "dan xom"
    And user clicks on register button
    And user clicks on the go back to home page link
    Then toast message:"Password" is visible
    And toast message:"Create a free account!" is visible


