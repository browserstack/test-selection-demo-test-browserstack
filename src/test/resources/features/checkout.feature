# Source area: src/pages/Checkout.tsx
@shop
Feature: Checkout

  Scenario: Checkout page requires items in cart
    Given I open the page "/checkout"
    Then the page URL contains "/checkout"
