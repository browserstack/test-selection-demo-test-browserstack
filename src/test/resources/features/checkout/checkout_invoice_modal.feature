@shop
Feature: Checkout invoice modal
  Scenario: Invoice modal displays line items
    Given I am logged in as a random demo user
    And I add product 2 to the cart
    When I check out and place the order
    Then the invoice modal for that order lists its line items
