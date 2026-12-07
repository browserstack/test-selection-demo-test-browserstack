@shop
Feature: Product remove from cart button
  Scenario: Remove from cart button appears for items
    Given I add product 2 to the cart
    When I use the remove-from-cart button on product 2
    Then product 2 has no remove-from-cart button
