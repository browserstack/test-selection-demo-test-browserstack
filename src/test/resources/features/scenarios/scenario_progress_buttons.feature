@scenarios
Feature: Scenario progress buttons
  Scenario: Progress buttons update status
    Given I am on the scenarios page
    When I click the progress button "progress-btn-100"
    Then the progress status contains "Complete"
    When I click the progress button "progress-btn-50"
    Then the progress status contains "In Progress"
