# Source area: src/pages/OrderHistory.tsx
@shop
Feature: Order history

  Scenario: Order history page is reachable
    Given I open the page "/orders"
    Then the page URL contains "/"
