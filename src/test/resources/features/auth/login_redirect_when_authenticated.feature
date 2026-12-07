@auth
Feature: Login redirect when authenticated
  Scenario: Visiting login while authenticated redirects to profile
    Given I am logged in as a random demo user
    When I open the login page again
    Then I am redirected to the profile page
