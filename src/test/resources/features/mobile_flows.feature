@regression
Feature: Sauce Labs mobile application

  Background:
    Given the app is on the login screen

  @smoke
  Scenario: Successful login
    When I login with valid credentials
    Then I should see the products screen

  @smoke
  Scenario: Unsuccessful login
    When I login with username "invalid_user" and password "wrong_password"
    Then I should see an invalid credentials message

  @smoke
  Scenario: Logout
    When I login with valid credentials
    And I open the menu and logout
    Then I should return to the login screen

  @regression
  Scenario: Add a product to the cart
    When I login with valid credentials
    And I add the first product to the cart
    Then the cart should contain the selected product
