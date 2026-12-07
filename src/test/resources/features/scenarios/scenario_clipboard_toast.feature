@scenarios
Feature: Scenario clipboard toast
  Scenario: Clipboard button shows link copied toast
    Given I am on the scenarios page
    When I click copy share link
    Then the copied value contains "https://demo-app.local/scenario"
