@scenarios
Feature: Scenario static id input
  Scenario: Static id field accepts input
    Given I am on the scenarios page
    When I type "ORD-2025-001" into the field with id "static-id-field"
    Then the field value is "ORD-2025-001"
