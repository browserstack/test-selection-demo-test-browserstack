@shop
Feature: Product filter iOS
  Scenario: Category filter limits results for iOS
    Given I am on the products page
    When I filter the catalog by category "ios" so product 1 disappears
    Then exactly 2 product cards remain
