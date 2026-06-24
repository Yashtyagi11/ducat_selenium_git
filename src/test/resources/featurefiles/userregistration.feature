Feature: User Signup

  Scenario: Validate the user signup with valid data
    Given user is on the homepage
    When user clicks on the signup or login link
    And usr enters a valid name and email
    |name|email|
    |ram |ram@gmail.com|
    And user clicks on the signup button
    Then usr navigates to the enter account information page
    When user fills in the required details
    |password|firstname|lastname|zipcode|day|month|year|country|state|
    |ram@123 |ramkumar |singh   |201014 |16 |03   |2003|india  |uttar pradesh|
    And user clicks on the create account button
    Then user should see the account creation success message