@shop
Feature: Cart remove item
  Scenario: Remove item link removes single item
    Given I add product 7 to the cart
    And I add product 8 to the cart
    When I open the cart
    And I remove the first cart item
    Then one fewer item is in the cart
