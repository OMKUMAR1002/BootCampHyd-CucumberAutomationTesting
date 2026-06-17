Feature: Checking Login & Logout Functionality

  Scenario: Successful Login with Valid Credentials
    Given User should Open Chrome browser
    When User should Enter Url in Browser
    When User should Navigate Home Page
    And Enter UserName and Password in Edit Box
    And Click On Login PushButton
    Then Message displayed Login Successfully