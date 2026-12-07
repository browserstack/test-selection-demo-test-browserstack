# Source area: src/contexts/CartContext.tsx, src/contexts/cart-store.ts
@shop
Feature: Cart

  Scenario: Cart badge is empty by default
    Given I open the home page
    Then the cart badge count is 0

  Scenario: Adding a product updates the cart badge
    Given I open the products page
    When I add product "1" to the cart
    Then the cart badge count is 1
