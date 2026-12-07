@shop
Feature: Product multi quantity cart
  Scenario: Adding multiple quantity persists in cart
    Given I add 3 units of product 3 to the cart
    When I open the cart
    Then the cart item shows quantity "x 3"
