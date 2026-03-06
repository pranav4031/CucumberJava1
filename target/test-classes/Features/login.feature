

Feature: feature to login test functinality


  @smoketest	
  Scenario: Check login is successful with valid credential
    
    Given user is on login page
    When user enter username and password
    And click on login button
    Then user is navigated to the home page
