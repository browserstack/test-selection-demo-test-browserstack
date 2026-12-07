# Source area: src/pages/Products.tsx, src/components/ProductCard.tsx, src/data/products.ts
@shop
Feature: Products

  Scenario: Products page lists products
    Given I open the products page
    Then at least 1 product card is shown
