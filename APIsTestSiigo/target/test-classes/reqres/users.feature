Feature: Reqres API Tests

  Background:
    * url 'https://reqres.in/api'
    * header x-api-key = 'reqres-free-v1'

  Scenario: Get a single user
    Given path '/users/2'
    When method GET
    Then status 200
    And match response.data.id == 2

  Scenario: Create a new user
    Given path '/users'
    And request { "name": "morpheus", "job": "leader" }
    When method POST
    Then status 201
    And match response.name == "morpheus"
    And match response.job == "leader"

  Scenario: Update a user
    Given path '/users/2'
    And request { "name": "morpheus", "job": "zion resident" }
    When method PUT
    Then status 200
    And match response.name == "morpheus"
    And match response.job == "zion resident"

  Scenario: Delete a user
    Given path '/users/2'
    When method DELETE
    Then status 204
