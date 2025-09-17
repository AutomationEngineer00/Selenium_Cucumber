@api
Feature: API Testing

  Scenario: POST request test
    When I send POST request to "/api/login" with body:
      """
      {
        "username": "test",
        "password": "test123"
      }
      """
    Then Response status should be 200