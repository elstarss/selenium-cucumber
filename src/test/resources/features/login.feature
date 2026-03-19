@login
Feature: As a user
  I want to log into the application
  So that I can access my account

  Scenario: Successful login
    Given I am on the login page
    When I log in with username "standard_user" and password "secret_sauce"
    Then I should be directed to the inventory page

  Scenario: Login with the incorrect password
    Given I am on the login page
    When I log in with username "standard_user" and password "wrong_password"
    Then I should see the error message "Epic sadface: Username and password do not match any user in this service"

  Scenario: Login with missing username
    Given I am on the login page
    When I log in with username "" and password "secret_sauce"
    Then I should see the error message "Epic sadface: Username is required"

  Scenario: Login with missing password
    Given I am on the login page
    When I log in with username "standard_user" and password ""
    Then I should see the error message "Epic sadface: Password is required"

  Scenario: Locked out user
    Given I am on the login page
    When I log in with username "locked_out_user" and password "secret_sauce"
    Then I should see the error message "Epic sadface: Sorry, this user has been locked out."
