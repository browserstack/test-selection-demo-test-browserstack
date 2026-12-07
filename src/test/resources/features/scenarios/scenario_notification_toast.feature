@scenarios
Feature: Scenario notification toast
  Scenario: Notification button shows toast
    Given I am on the scenarios page
    When I click the submit notification button
    Then a toast titled "Demo notification" is shown
