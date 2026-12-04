@ui @mock
Feature: Notes UI Mock Verification

  Background:
    Given user clicks on welcome page Login button
    * user fills in authenticated user email
    * user fills in authenticated user password
    * user clicks on login page login button

#  Scenario: User logs in and sees 6 mocked notes
#    When user mocks GET notes response with "src/test/resources/notes_6.json"
#    And user counts notes after
#    Then number of notes should be "6"
#
#  Scenario: User sees error message when creating a new note fails with 500
#    When user mocks POST notes failure with status 500 and message "Failed to create note"
#    And user clicks on add new note button
#    And user fills note title
#    And user fills note description
#    And user selects note category: "Work"
#    And user clicks on new note create button
#    Then toast message:"Failed to create note" is visible
#
#  Scenario: User sees error message when editing a note fails with 500
#    When user mocks PUT notes failure with status 500 and message "Failed to edit note"
#    And API creates a new note
#    And user refreshes the web page
#    And user opens API generated note for "Edit"
#    And user fills note title
#    And user fills note description
#    And user selects note category: "Personal"
#    And user clicks on existing note save button
#    Then toast message:"Failed to edit note" is visible

#  Scenario: User sees error message when deleting a note fails with 500
#    When user mocks DELETE notes failure with status 500 and message "Failed to delete note"
#    And API creates a new note
#    And user refreshes the web page
#    And user counts notes before
#    And user opens API generated note for "Delete"
#    And click on confirmation popup "Delete" button
#    Then toast message:"Failed to delete note" is visible

  Scenario: User sees error message when login fails with 500
    When user clicks on logout button
    And  user mocks POST login failure with status 500 and message "Failed to login"
    And user clicks on welcome page Login button
    And user fills in authenticated user email
    And user fills in authenticated user password
    And user clicks on login page login button
    Then toast message:"Failed to login" is visible





