@auth
Feature: Login password toggle
  Scenario: Show password toggle changes input type
    Given I am on the login page
    Then the password field type is "password"
    When I click show password
    Then the password field type is "text"
