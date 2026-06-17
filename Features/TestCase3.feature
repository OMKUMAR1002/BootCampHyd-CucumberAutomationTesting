Feature: Checking Login & Logout Functionality

  Scenario: Login with Invalid Password
    Given User should Open Chrome browser
    When User should Enter Url in Browser
    When User should Navigate Home Page
    And Enter Valid UserName and Invalid Password in Edit Box
    And Click On Login PushButton
    Then Error Message displayed for Invalid Password
