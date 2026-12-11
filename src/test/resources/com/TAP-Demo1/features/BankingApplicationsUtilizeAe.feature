
Feature: BankingApplicationsUtilizeAe @feature_user_login

Background: 
  Given the user is on the user profile section

@encryption_failure
Scenario Outline: Banking applications utilize AES encryption
  When I enter personal information with name "<name>", address "<address>", and phone number "<phone_number>"
  And I simulate a failure in the encryption process
  And I click on the "Save" button
  Then the application displays an error message regarding encryption failure
  And there are no new entries stored in the database
  And the user is prompted to retry the action
  And the user data remains unchanged in the database

Examples:
  | name    | address                          | phone_number |
  | krishna | 123 Main St, Anytown, USA       | 9876543210   |

@encrypted_data_access_error
Scenario Outline: Validate error on unencrypted data access
  When the application simulates a scenario where data is not encrypted
  And the user clicks the "View Profile" button
  Then the application should display an error message regarding unencrypted data
  And no data should be displayed to the user
  And the user should be informed of the issue and advised to contact support
  And the database should remain unchanged

Examples:
  |   |
  |   |

@unencrypted_batch_upload
Scenario Outline: Validate that the application prevents batch upload if any data is unencrypted
  When the admin selects the file containing unencrypted batch data
  And the admin clicks on the "Upload" button
  Then the application displays an error message regarding unencrypted data
  And no new data is stored in the database
  And the admin is prompted to correct the data and retry
  Then the database remains unchanged

Examples:
  | unencrypted_batch_data |
  | sample_file.csv        |

@error-unencrypted_feedback
Scenario Outline: Validate that the application returns an error when attempting to submit unencrypted feedback data
  When the application attempts to submit feedback data that is not encrypted
  And the user clicks the Submit button
  Then the application should display an error message regarding unencrypted data
  And no feedback should be stored in the database
  And the user should be informed of the issue and advised to correct it
  And the database should remain unchanged

Examples:
  | feedback_data |
  | unencrypted   |

@unencrypted_statement_error
Scenario Outline: Validate error for unencrypted statement generation
  When the application attempts to generate a statement with unencrypted data
  And the user clicks the Download button
  Then the application should display an error message regarding unencrypted data
  And no statement should be generated or stored in the database
  And the user should be informed of the issue and advised to contact support
  And the database should remain unchanged

Examples:
  | unencrypted_data |
  | mock_failure      |

@notification_unencrypted_error
Scenario Outline: Validate error generation with unencrypted data
  When the notification data is not encrypted
  And the user triggers a new notification
  Then the application displays an error message regarding unencrypted data
  And no notification is generated or stored in the database
  And the user is informed of the issue and advised to contact support
  And the database remains unchanged

Examples:
  | notification_data |
  | unencrypted_data  |

  @verify_aes_encryption
  Scenario Outline: Banking applications utilize AES encryption
    When the user enters <data_size> for personal information
    And the user clicks on the "Save" button
    Then the maximum data size is successfully saved
    And the data is stored in the database
    And the retrieved data is in an encrypted format
    And the data cannot be read in plain text
    And the encryption method is confirmed as AES with 256-bit keys

    Examples:
      | data_size               |
      | a * 100                 |

@verify_aes_encryption
Scenario Outline: Banking applications utilize AES encryption
  When I enter personal information
    | field        | value                     |
    | name         | <name>                   |
    | address      | <address>                |
    | phone number | <phone_number>           |
  And I click on the "Save" button
  Then the user should see a confirmation message
  And the data should be stored in the database
  And the data should be encrypted using AES with 256-bit keys
  And no plain text data should be visible in the database

Examples:
  | name     | address                     | phone_number |
  | krishna  | 123 Main St, Anytown, USA  | 9876543210   |

@verify_aes_decryption
Scenario Outline: Banking applications utilize AES encryption
  When the user clicks on the "View Profile" button
  And the user waits for the profile data to load
  Then the displayed data should match the original input
  And the data should remain encrypted in the database
  And the user can log out and log back in without issues

Examples:
  | original input |
  | <original_input> |

  @transaction_encryption
  Scenario Outline: Banking applications utilize AES encryption
    When I initiate a new transaction
    And I enter the transaction details
    And I confirm the transaction
    Then the transaction history should show the new transaction
    And the transaction data should be encrypted in the database

  Examples:
    | transaction_details |
    | amount, recipient    |

@verify_aes_encryption
Scenario Outline: Banking applications utilize AES encryption
  When the user fills in required fields (name, email, password)
  And the user clicks on the "Create Account" button
  Then the account creation should be successful with a confirmation message
  And the data should be stored in the database
  And the data should be encrypted using AES with 256-bit keys
  And no plain text data should be visible in the database

Examples:
  | name        | email              | password   |
  | John Doe   | john@example.com   | Password123|

@successful_backup
Scenario Outline: Banking applications utilize AES encryption
  When the user initiates a backup of user data
  Then a backup confirmation message is displayed
  And the backup data is stored in the designated location
  And the backup data is encrypted using AES with 256-bit keys
  And no plain text data is visible in the backup storage

Examples:
  | action                       |
  | Initiate a backup of user data |

@verify_aes_encryption
Scenario Outline: Banking applications utilize AES encryption
  When the user changes notification preferences
  And the user clicks the "Save Settings" button
  Then the user should see a confirmation message
  And the settings data should be stored in the database
  And the settings data should be encrypted using AES with 256-bit keys
  And no plain text settings data should be visible in the database

Examples:
  | notification_preferences |
  | <preferences>           |

@submit_feedback
Scenario Outline: Banking applications utilize AES encryption
  When I enter feedback details <feedback_details>
  And I click on the "Submit Feedback" button
  Then the feedback submission is successful with a confirmation message
  And the feedback data is stored in the database
  And the feedback data is encrypted using AES with 256-bit keys
  And no plain text feedback data is visible in the database

Examples:
  | feedback_details                                                        |
  | This application is great! I love the features and user interface.     |
