Feature: Amazon Login Test
  Scenario: Login with valid credentials
    Given user is on "amazon_url" home page
    And user clicks on login button
    And user enters valid username and password
    Then user click on signin button to verify successfull login with user "Harish"
  
  
  Scenario: Login with inValid credentials
    Given user is on "amazon_url" home page
    And user clicks on login button
    And user enters invalid username and password
    Then user click on signin button to verify failed login error message "Your password is incorrect"
   