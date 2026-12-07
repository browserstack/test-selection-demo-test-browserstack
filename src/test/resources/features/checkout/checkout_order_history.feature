@shop
Feature: Checkout order history
  Scenario: Can place order and reach order history
    Given I am logged in as a random demo user
    And I add product 1 to the cart
    When I check out and place the order
    Then the order history lists at least one order
