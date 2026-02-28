Feature: ParaBank account access
  In order to manage my banking quickly
  As a registered ParaBank user
  I want to sign in and view my account summary

  Scenario: Successful sign in with valid credentials
    Given I am on the ParaBank login page
    When I log in to ParaBank with username "john" and password "demo"
    Then I should see the accounts overview page
