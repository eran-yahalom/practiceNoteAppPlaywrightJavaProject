@crud @ui
Feature: CRUD tests from UI

  Background:
    Given user clicks on welcome page Login button
    * user fills in authenticated user email
    * user fills in authenticated user password
    * user clicks on login page login button

  Scenario Outline: Create new note
    And  user counts notes before
    And user clicks on add new note button
    And user fills note title
    And user fills note description
    And user selects note category: "<category>"
    And user clicks on new note create button
    And user counts notes after
    And note was added successfully
    Examples:
      | category |
      | Work     |
      | Home     |
      | Personal |

  Scenario: Edit a note
    And  user counts notes before
    And API creates a new note
    And user refreshes the web page
    And user opens API generated note for "Edit"
    And user fills note title
    And user fills note description
    And user selects note category: "Personal"
    And user clicks on existing note save button
    Then note updated successfully

  Scenario: Create new note and get DevTools status
    And user clicks on add new note button
    And user fills note title
    And user fills note description
    And user selects note category: "Work"
    Then the CRUD Browser DevTools "POST" response status code should be "200"

  Scenario: Edit a note and get DevTools status
    And API creates a new note
    And user refreshes the web page
    And user opens API generated note for "Edit"
    And user fills note title
    And user fills note description
    And user selects note category: "Personal"
    Then the CRUD Browser DevTools "GET" response status code should be "200"

  Scenario: Delete a note from UI
    And API creates a new note
    And user refreshes the web page
    And user counts notes before
    And user opens API generated note for "Delete"
    And click on confirmation popup "Delete" button
    And user counts notes after
    Then note was dec successfully

  Scenario: Delete a note from UI and get DevTools status
    And API creates a new note
    And user refreshes the web page
    And user opens API generated note for "Delete"
    Then the CRUD Browser DevTools "DELETE" response status code should be "200"

  Scenario: Enter wrong login credentials and get DevTools status
    When user clicks on logout button
    And user clicks on welcome page Login button
    And user fills in authenticated user email
    And user fills in password: "Bb266556!"
    And the Browser DevTools "POST_LOGIN" response status code should be "401"
    Then toast message:"Incorrect email address or password" is visible