# Author Garishma
Feature: CRUD ops on multiple data table

  Background:
    Given Base URI is set for multiple data table

  Scenario: Creating project with data table multiple data
    When I send POST request with project details
      | createdBy | projectName | status    | teamSize |
      | Gari      | Prrroj1111  | Created   | 0        |
      | Gari      | Prrroj1122  | Completed | 0        |
      | Gari      | Prrroj1133  | Created   | 0        |
      | Gari      | Prrroj1144  | Completed | 0        |
    Then response status code should be 201 for data multi
