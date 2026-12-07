@shop
Feature: Product filter android
  Scenario: Category filter limits results for Android
    Given I am on the products page
    When I filter the catalog by category "android" so product 2 disappears
    Then exactly 8 product cards remain
