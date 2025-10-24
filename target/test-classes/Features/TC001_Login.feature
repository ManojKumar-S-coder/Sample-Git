@Login
Feature: Verifying Login Module
  This feature verifies the login functionality of the OMR Branch hotel application 
  with valid and invalid credentials using different approaches.
  
  Background:
  	Given User is on the OMR Branch hotel page


  Scenario Outline: Verifying login with valid credentials without Enter Key
    When User enters "<User name>" and "<Password>"
    Then User should verify success message after login "Welcome <First name>"

    Examples: 
      | User name | Password | First name |
      | manojmani9786@gmail.com | Saravanan@975 | Manoj Kumar |

  Scenario Outline: Verifying login with valid credentials with Enter Key using Robot Class
    When User enters "<User name>" and "<Password>" with enter key
    Then User should verify success message after login "Welcome <First name>"

    Examples: 
      | User name | Password | First name |
      | manojmani9786@gmail.com | Saravanan@975 | Manoj Kumar |

  Scenario Outline: Verifying login with invalid credentials
    When User enters "<User name>" and "<Password>"
    Then User should verify error message after login "Invalid Login details or Your Password might have expired."

    Examples: 
      | User name | Password |
      | manojmani9786@gmail.com | saravanan@975 |
