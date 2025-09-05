Feature: Get User API

  Scenario: Get details of a user by ID
    Given I set the base API endpoint
    When I send a GET request to the user endpoint
    Then the response status code should be 200
    And the response should contain the expected user name
