@scenarios
Feature: Scenarios CTA navigation
  Scenario: Primary CTA navigates to scenarios
    Given I am on the home page
    When I click the primary call to action
    Then the scenarios page is shown
