@shop
Feature: Cart badge default
  Scenario: Cart badge starts at zero
    Given I am on the home page
    Then the cart badge shows "0"
