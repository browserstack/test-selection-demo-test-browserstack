@shop
Feature: Product catalog default load
  Scenario: Catalog default shows all products
    Given I am on the products page
    Then 10 product cards are shown
