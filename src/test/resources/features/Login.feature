@login @ui
Feature: Test login operations

  Background:
    Given user clicks on welcome page Login button

  Scenario: Successful login
    When user fills in email: "eran@gmail.com"
    And user fills in password: "Aa123456!"
    And user clicks on login page login button
    Then home page is displayed

  Scenario Outline: unsuccessful login-incorrect fields
    When user fills in email: "<user>"
    And user fills in password: "<password>"
    And user clicks on login page login button
    Then toast message:"Incorrect email address or password" is visible
    Examples:
      | user            | password  |
      | aaa@yopmail.com | Aa123456! |
      | bbb@yopmail.com | Cc123456! |

  Scenario Outline: unsuccessful login-missing field validation
    When user fills in email: "<user>"
    And user fills in password: "<password>"
    And user clicks on login page login button
    Then toast message:"<error>" is visible
    Examples:
      | user            | password  | error                     |
      | aaa@yopmail.com |           | Password is required      |
      |                 | Cc123456! | Email address is required |

  Scenario: Login to secured url
    When user navigates to secure url
    And user fills in email: "practice"
    And user fills in password: "SuperSecretPassword!"
    And user clicks on login page login button
    Then toast message:"Secure Area page for Automation Testing Practice" is visible

  Scenario: Login with google
    When user clicks on login with google button
    And user selects the first google account
    And home page is displayed

  Scenario: Logout from UI
    When user fills in authenticated user email
    And user fills in authenticated user password
    And user clicks on login page login button
    And home page is displayed
    And user clicks on logout button
    Then toast message:"Welcome to Notes App" is visible

  Scenario: Logout from API
    When user fills in authenticated user email
    And user fills in authenticated user password
    And user clicks on login page login button
    And home page is displayed
    Then API performs logout successfully

  Scenario: API deletes user account
    When API deletes the user account
    When user fills in authenticated user email
    And user fills in authenticated user password
    And user clicks on login page login button
    Then toast message:"Incorrect email address or password" is visible







