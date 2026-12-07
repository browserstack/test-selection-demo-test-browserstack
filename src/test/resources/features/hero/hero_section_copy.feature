@home
Feature: Hero section copy
  Scenario: Hero section displays expected copy
    Given I am on the home page
    Then the hero title contains "Demo Playground" and the subtitle contains "BrowserStack-ready"
