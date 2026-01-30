Feature: login in a page

  Scenario: check the login in a page with valid credentials
    Given browser is ready to open
    When user is on login page
    And user enters <name> and <password>
    Then click on login

    Examples: 
      |     name      |   password   |
      | standard_user | secret_sauce |
      | problem_user  | secret_sauce |
