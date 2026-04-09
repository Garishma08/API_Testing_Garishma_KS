# Author Gari
Feature: Create Multiple Projects in Ninza12 HRM

  Background:
    Given Base URI is set for Ninza12

  Scenario Outline: Create project with different data
    When I send POST request with "<projectName>" "<createdBy>" "<status>" <teamSize>
    Then response status of Ninza12 should be 201
    And ninza12 response should contain "<projectName>"

    Examples:
      | projectName     | createdBy | status    | teamSize |
      | Ninza_Project61 | Gari      | Created   | 0        |
      | Ninza_Project71 | Shamee    | Ongoing   | 0        |
      | Ninza_Project81 | Shinee    | Completed | 0        |
      | Ninza_Project91 | Akshu     | Created   | 0        |
      | Ninza_Project01 | Aishu     | Ongoing   | 0        |
