@auth
Feature: Login invalid credentials
  Scenario: Login fails with invalid credentials
    Given I am on the login page
    When I submit the login form with "fake@example.com" and "wrong-password"
    Then the inline login error mentions "Login failed"
