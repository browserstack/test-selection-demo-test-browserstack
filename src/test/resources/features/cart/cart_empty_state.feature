@shop
Feature: Cart empty state
  Scenario: Cart shows empty state for empty cart
    Given I am logged in as a random demo user
    When I open the cart
    Then the cart is empty
