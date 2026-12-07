@shop
Feature: Order history latest entry
  Scenario: Latest order appears first
    Given I am logged in as a random demo user
    And I add product 3 to the cart
    When I check out and place the order
    Then ordering product 4 puts a new order first in history
