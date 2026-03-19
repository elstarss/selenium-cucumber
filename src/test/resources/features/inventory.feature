@inventory
Feature: As a user
  I want to browse the products
  So that I can choose items to add to my cart

  Background:
    Given I am logged in as "standard_user" with password "secret_sauce"

  Scenario: View the list of products
    When I am on the inventory page
    Then I should see a list of products

  Scenario: Add a product to the cart
    When I add "Sauce Labs Backpack" to the cart
    Then the cart badge should show 1

  Scenario: Add multiple products to the cart
    When I add "Sauce Labs Backpack" to the cart
    And I add "Sauce Labs Bike Light" to the cart
    Then the cart badge should show 2

  Scenario: Open the cart from the inventory page
    When I open the cart
    Then I should be on the cart page

  Scenario: Sort products from A to Z
    When I sort products by "Name (A to Z)"
    Then the first product should be "Sauce Labs Backpack"

  Scenario: Sort products from Z to A
    When I sort products by "Name (Z to A)"
    Then the first product should be "Test.allTheThings() T-Shirt (Red)"

  Scenario: Sort products by price low to high
    When I sort products by "Price (low to high)"
    Then the first product price should be 7.99

  Scenario: Sort products by price high to low
    When I sort products by "Price (high to low)"
    Then the first product price should be 49.99





























