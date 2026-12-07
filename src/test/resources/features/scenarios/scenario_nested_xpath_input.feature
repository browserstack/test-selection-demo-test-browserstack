@scenarios
Feature: Scenario nested xpath input
  Scenario: Nested xpath input is interactable
    Given I am on the scenarios page
    When I type "Nested input text" into the field with id "xpath-input"
    Then the field value is "Nested input text"
