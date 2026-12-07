@auth
Feature: Profile link guard
  Scenario: Profile link redirects to login when logged out
    Given I am on the home page
    When I click the profile button
    Then I land on the login page titled "Welcome Back"
