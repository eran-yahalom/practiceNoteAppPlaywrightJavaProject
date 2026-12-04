@ui @home
Feature: home page add/edit/delete note

  Background:
    Given user clicks on welcome page Login button
    * user fills in authenticated user email
    * user fills in authenticated user password
    * user clicks on login page login button

  Scenario: Create new note from API
    And  user counts notes before
    And API creates a new note
    And user refreshes the web page
    And user counts notes after
    And note was added successfully

  Scenario: View a note
    And API creates a new note
    And user refreshes the web page
    And user opens API generated note for "View"
    Then note view is displayed successfully

  Scenario Outline: filter notes by category
    When user clicks on add new note button
    And user fills note title
    And user fills note description
    And user selects note category: "<category type>"
    And user clicks on new note create button
    And user clicks on category "<category button>" button
    And note color matches category "<category color>" color
    And user counts notes after
    Then number of notes should be "1"

    Examples:
      | category type | category color | category button |
      | Work          | Blue           | All             |
      | Home          | Orange         | Home            |
      | Work          | Blue           | Work            |
      | Personal      | Green          | Personal        |

  Scenario: API retrieve all user notes-user don't have notes
    When API gets all notes
    Then API verify user do not have notes

  Scenario: API retrieve all user notes-user have notes
    When API creates a new note
    And API gets all notes
    Then API verify all notes were received successfully

  Scenario: API retrieve user note by note id
    When API creates a new note
    And API gets note details by note id
    Then API verify note was received successfully

  Scenario: API updates a note
    When API creates a new note
    And user prepares new note title "New title" to update note
    And user prepares new note description "New desc" to update note
    And user prepares new note category "Work" to update note
    And user prepares new note isCompleted true to update note
    And API updates the note with new data
    And user clicks on logout button
    And user clicks on welcome page Login button
    And user fills in authenticated user email
    And user fills in authenticated user password
    And user clicks on login page login button
    And home page is displayed
    And user opens API generated note for "Edit"
    Then API was updated successfully

  Scenario Outline: API updates note completed field
    When API creates a new note
    And API updates note completed field with value <completed status>
    And user clicks on logout button
    And user clicks on welcome page Login button
    And user fills in authenticated user email
    And user fills in authenticated user password
    And user clicks on login page login button
    And home page is displayed
    And user opens API generated note for "Edit"
    Then API completed field was updated successfully to <completed status>
    Examples:
      | completed status |
      | true             |
      | false            |

  Scenario: Delete a note from API
    And API creates a new note
    And user refreshes the web page
    And user counts notes before
    And API deletes the note
    And user refreshes the web page
    And user counts notes after
    Then note was dec successfully


