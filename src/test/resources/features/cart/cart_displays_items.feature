@shop
Feature: Cart displays items
  Scenario: Cart displays items added from catalog
    Given I add product 4 to the cart
    When I open the cart
    Then the cart lists "Galaxy Note"
