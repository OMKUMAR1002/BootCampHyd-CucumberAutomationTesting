Feature: Checking Login & Logout Functionality

  Scenario: Login with Invalid Username
    Given User should Open Chrome browser
    When User should Enter Url in Browser
    When User should Navigate Home Page
    And Enter Invalid UserName and Valid Password in Edit Box
    And Click On Login PushButton
    Then Error Message displayed for Invalid Username
