@login
Feature: Login

  Scenario: Successful login with valid credentials
    Given the Saucedemo login page is loaded
    When I enter "standard_user" in the username field
    And I enter "secret_sauce" in the password field
    And I click the Login button
    Then I should be redirected to the products page
  @skip
  Scenario Outline: Login with invalid credentials shows error
    Given the Saucedemo login page is loaded
    When I enter "<username>" in the username field
    And I enter "<password>" in the password field
    And I click the Login button
    Then an error message should appear containing "<error_message>"

    Examples:
      | username        | password     | error_message                            |
      | locked_out_user | secret_sauce | Sorry, this user has been locked out     |
      | standard_user   | wrong_pass   | Username and password do not match       |
      |                 | secret_sauce | Username is required                     |
      | standard_user   |              | Password is required                     |
      | invalid_user    | invalid_pass | Username and password do not match       |
