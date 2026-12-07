# Source area: src/components/LoginForm.tsx, src/contexts/UserContext.tsx
@auth
Feature: Login

  Scenario: Invalid credentials show an inline error
    Given I open the login page
    When I log in with "fake@example.com" and "wrong-password"
    Then I see the login error banner

  @wip
  Scenario: Password visibility toggle
    Given I open the login page
    When I toggle password visibility
    Then the password field type is "text"
