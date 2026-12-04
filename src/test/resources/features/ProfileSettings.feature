@ui @profile
Feature: Test profile page

  Background:
    Given user clicks on welcome page Login button
    * user fills in authenticated user email
    * user fills in authenticated user password
    * user clicks on login page login button

  Scenario: Check profile page data
    When user clicks on profile button
    And profile settings user id is correct
    And profile settings full name is correct
    And profile settings email is correct
    And profile settings company field is empty
    And profile settings phone number field is empty

  Scenario: API gets user profile successfully
    When API gets user profile
    Then API gets user profile details are correct

  Scenario: API updates user profile
    When API updates user profile
    And user clicks on profile button
    Then Api update profile was successful

