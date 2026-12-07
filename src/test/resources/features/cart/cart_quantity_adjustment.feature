@shop
Feature: Cart quantity adjustment
  Scenario: Increment and decrement buttons update quantity
    Given I add product 5 to the cart
    When I open the cart
    Then incrementing then decrementing the quantity shows "2" then "1"
