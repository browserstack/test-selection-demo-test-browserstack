@auth
Feature: Logout clears session
  Scenario: Logout from profile clears session
    Given I am logged in as a random demo user
    When I log out from the profile page
    Then the login page header is shown
