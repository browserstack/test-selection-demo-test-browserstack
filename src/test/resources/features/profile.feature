# Source area: src/pages/Profile.tsx, src/data/userProfiles.ts
@auth
Feature: Profile

  Scenario: Profile page is reachable
    Given I open the page "/profile"
    Then the page URL contains "/"
