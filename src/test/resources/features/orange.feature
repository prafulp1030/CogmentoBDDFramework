Feature: Test Orange HRM Application

  Background:
    Given user is on login page
    When user enter valid username and password
    And user click on login button

  Scenario: create new employee in pim page
    Given user click in pim link
    And user click on add employee button
    When user enter first name and last name
    And user click on save button
