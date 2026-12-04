@apiNegativeTests @ui
Feature: Test API negative data

  Scenario Outline: Enter invalid login data
    When API gets incorrect "<email>" or "<password>" details
    Then API get "<error>" error status
    Examples:
      | email             | password  | error |
      | eran1@yopmail.com |           | 400   |
      |                   | Aa123456! | 400   |
      | eran@yopmail.com  | assssaa   | 401   |
      | a11@yopmail.com   | Aa123456! | 401   |
      | eran1@gmail.com   | Aa123456  | 401   |
      |                   |           | 400   |

  Scenario Outline: Enter invalid registration data
    When API gets incorrect "<full name>" or "<email>" or "<password>" details
    Then API get "<error>" error status
    Then API get "<error message>" error message
    Examples:
      | full name      | email             | password  | error | error message                                 |
      | dan  robertson | eran1@yopmail.com |           | 400   | Password must be between 6 and 30 characters  |
      | ron  robertson |                   | Aa123456! | 400   | A valid email address is required             |
      |                | eran@yopmail.com  | Aa123456! | 400   | User name must be between 4 and 30 characters |

  Scenario Outline: Get user profile with invalid auth token
    When API gets incorrect auth token "<authentication token>"
    Then API get "<error code>" error status
    Then API get "<error message>" error message
    Examples:
      | authentication token | error code | error message                                                    |
      | sdsd89898            | 401        | Access token is not valid or has expired, you will need to login |
      |                      | 401        | No authentication token specified in x-auth-token header         |

  Scenario Outline: Api fails updating a user profile
    When API updates user profile with incorrect "<full name>" or "<phone>" or "<company>" details
    Then API get "<error code>" error status
    Then API get "<error message>" error message
    Examples:
      | full name | phone    | company | error code | error message                                  |
      | rom mor   | 401      | eran    | 400        | Phone number should be between 8 and 20 digits |
      | dan don   | 12345678 |         | 400        | xxxxx                                          |
      |           | 12345678 | eran    | 400        | User name must be between 4 and 30 characters  |

  Scenario Outline: Api Sends an  invalid password reset link to the user's email address
    When API Sends a password reset link to the user's email address "<email>"
    Then API get "<error code>" error status
    Then API get "<error message>" error message
    Examples:
      | email           | error code | error message                                 |
      | abb@yopmail.com | 401        | No account found with the given email address |
      |                 | 400        | A valid email address is required             |

  Scenario Outline: API Verify that the provided invalid password reset token
    When API Verify that the provided password reset invalid token "<email token>"
    Then API get "<error code>" error status
    Then API get "<error message>" error message
    Examples:
      | email token | error code | error message                                               |
      |             | 401        | The provided password reset token is invalid or has expired |
      | 1234567     | 401        | The provided password reset token is invalid or has expired |

  Scenario Outline: Api Reset a user's password with a invalid password reset token and a new password
    When API Reset a user's password with a invalid mail token "<email token>" and a invalid password "<email>"
    Then API get "<error code>" error status
    Then API get "<error message>" error message
    Examples:
      | email token | email     | error code | error message                                    |
      |             |           | 400        | New password must be between 6 and 30 characters |
      |             | Aa123456! | 400        | Token must be between 64 characters              |
      | 12221       | Aa123456! | 400        | Token must be between 64 characters              |

  Scenario Outline: Api Change a user's password by providing the user's invalid current password and the new password.
    When API changes password with invalid old "<old password>" and a invalid new "<new password>" password
    Then API get "<error code>" error status
    Then API get "<error message>" error message
    Examples:
      | old password | new password | error code | error message                                        |
      |              |              | 400        | Current password must be between 6 and 30 characters |
      |              | Aa123456!    | 400        | Current password must be between 6 and 30 characters |
      | Aa123456!    |              | 400        | New password must be between 6 and 30 characters     |
      | Dd123456!    | Aa123456!    | 400        | The current password is incorrect                    |
      | Aa123456!    | Aa123456!    | 400        | The current password is incorrect                    |

  Scenario Outline: Api Log out the currently authenticated user with invalid token.
    When API Log out the currently authenticated user by invalid token "<token>"
    Then API get "<error code>" error status
    Then API get "<error message>" error message
    Examples:
      | token                     | error code | error message                                                    |
      |                           | 401        | No authentication token specified in x-auth-token header         |
      | wdwewewewwweeeweweeewewwe | 401        | Access token is not valid or has expired, you will need to login |

  Scenario Outline: Api Deletes the authenticated user account with invalid token
    When API deletes the authenticated user account invalid token "<token>"
    Then API get "<error code>" error status
    Then API get "<error message>" error message
    Examples:
      | token                     | error code | error message                                                    |
      |                           | 401        | No authentication token specified in x-auth-token header         |
      | wdwewewewwweeeweweeewewwe | 401        | Access token is not valid or has expired, you will need to login |

  Scenario Outline: Api Creates a new note with invalid given title, description, category and user id.
    When API Creates a new note with the invalid title "<title>",description "<description>",category "<category>" and user id.
    Then API get "<error code>" error status
    Then API get "<error message>" error message
    Examples:
      | title     | description      | category | error code | error message                                                |
      |           |                  |          | 400        | Title must be between 4 and 100 characters                   |
      | eran      |                  |          | 400        | Description must be between 4 and 1000 characters            |
      | eran note | description test |          | 400        | Category must be one of the categories: Home, Work, Personal |

  Scenario Outline: Api fail to get all notes.
    When API Retrieve a list of notes for the authenticated user by invalid token "<token>"
    Then API get "<error code>" error status
    Then API get "<error message>" error message
    Examples:
      | token         | error code | error message                                                    |
      |               | 401        | No authentication token specified in x-auth-token header         |
      | 2323323232332 | 401        | Access token is not valid or has expired, you will need to login |

  Scenario Outline: Api get note by invalid note id.
    When API Retrieve a note by invalid note id "<note id>"
    Then API get "<error code>" error status
    Then API get "<error message>" error message
    Examples:
      | note id       | error code | error message              |
      |               | 200        | No notes found             |
      | dddssdssdddsd | 400        | Note ID must be a valid ID |

  Scenario Outline: Api updates existing note with invalid title,description,completed or category
    When API creates a new note
    And API updates an existing note with invalid title "<title>" description "<description>" completed <isCompleted> or category "<category>"
    Then API get "<error code>" error status
    And API get "<error message>" error message

    Examples:
      | title       | description | isCompleted | category | error code | error message                                                |
      | Valid Title |             | true        | Work     | 400        | Description must be between 4 and 1000 characters            |
      |             | Valid Desc  | false       | Work     | 400        | Title must be between 4 and 100 characters                   |
      | Valid Title | Valid Desc  | false       |          | 400        | Category must be one of the categories: Home, Work, Personal |
      | Valid Title | Valid Desc  | false       | cohen    | 400        | Category must be one of the categories: Home, Work, Personal |