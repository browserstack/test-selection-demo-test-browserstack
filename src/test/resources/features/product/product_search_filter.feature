@shop
Feature: Product search filter
  Scenario: Search filters results
    Given I am on the products page
    When I search products for "pixel"
    Then exactly 1 product cards remain
