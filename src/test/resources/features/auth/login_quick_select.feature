@auth
Feature: Login quick select
  Scenario: Quick select user can login
    When I log in with the first quick-select demo user
    Then the profile page shows that user's email
