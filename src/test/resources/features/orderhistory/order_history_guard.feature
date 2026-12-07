@shop
Feature: Order history guard
  Scenario: Order history route is guarded
    When I open the order history page
    Then the login form is shown
