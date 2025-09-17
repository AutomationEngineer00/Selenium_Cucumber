@web
Feature: Login functionality

  Scenario Outline: Successful login
    Given I navigate to login page
    When I login with "validUser" and "validPass"
    Then I should see dashboard
    Examples:
      | validUser | validPass |
      |           |           |