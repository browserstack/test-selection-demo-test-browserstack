@shop
Feature: Cart clear all
  Scenario: Clear cart button removes all items
    Given I add product 1 to the cart
    And I add product 2 to the cart
    When I open the cart
    And I clear the cart
    Then the cart is empty
