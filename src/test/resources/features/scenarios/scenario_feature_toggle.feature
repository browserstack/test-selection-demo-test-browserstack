@scenarios
Feature: Scenario feature toggle
  Scenario: Feature toggle changes visual state
    Given I am on the scenarios page
    When I click the feature toggle
    Then the feature toggle turns blue
