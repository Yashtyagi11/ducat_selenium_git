Feature: cucumber demo examples



  Background:
    Given user go to login page
    When enter correct login credentials
    And press the enter button
@valid
  Scenario: validate the login functionality


    Then user should login successfully
    And profile pic appears
@invalid
  Scenario: validate the login functionality


    Then user should login successfully
    And profile pic appears