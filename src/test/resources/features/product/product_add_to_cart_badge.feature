@shop
Feature: Product add to cart badge
  Scenario: Add to cart updates badge count
    Given I am on the products page
    When I add product 1 to the cart
    Then the cart badge went up by 1
