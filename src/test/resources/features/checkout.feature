@checkout
Feature: Checkout

  Background:
    Given the Saucedemo login page is loaded
    When I enter "standard_user" in the username field
    And I enter "secret_sauce" in the password field
    And I click the Login button
    And I add "Sauce Labs Backpack" to the cart
    And I navigate to the cart page
    And I click the Checkout button

  Scenario: Successfully complete full checkout
    When I enter "John" in the first name field
    And I enter "Doe" in the last name field
    And I enter "12345" in the zip code field
    And I click the Continue button
    Then the order summary page should be displayed
    When I click the Finish button
    Then the confirmation message should display "Thank you for your order!"

  Scenario Outline: Checkout fails when required field is missing
    When I enter "<first_name>" in the first name field
    And I enter "<last_name>" in the last name field
    And I enter "<zip_code>" in the zip code field
    And I click the Continue button
    Then an error message should appear containing "<error_message>"

    Examples:
      | first_name | last_name | zip_code | error_message           |
      |            | Doe       | 12345    | First Name is required  |
      | John       |           | 12345    | Last Name is required   |
      | John       | Doe       |          | Postal Code is required |
