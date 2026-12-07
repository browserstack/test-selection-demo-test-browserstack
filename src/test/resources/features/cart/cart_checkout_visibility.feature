@shop
Feature: Cart checkout visibility
  Scenario: Checkout button hidden when logged out
    Given I add product 6 to the cart
    When I open the cart
    Then the cart notice asks me to log in
