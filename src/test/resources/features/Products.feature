Feature: Products Page
  As a user
  I want to browse products and view product details
  So that I can find items I want to purchase

  Scenario: Verify all products are displayed on Products page
    Given I navigate to the homepage
    When I click on Products menu
    Then I should see the All Products page
    And the product list should be visible

  Scenario: Verify product details page opens correctly
    Given I navigate to the homepage
    When I click on Products menu
    And I click on the first product View Product link
    Then I should see the product detail page with name price availability and other info

  Scenario: Verify Test Cases page loads successfully
    Given I navigate to the homepage
    When I click on Test Cases button
    Then I should be navigated to the test cases page

  Scenario: Verify product search returns results
    Given I navigate to the homepage
    When I click on Products menu
    And I search for product "dress"
    Then I should see the searched products section

  @new_negative
  Scenario: Verify product search with invalid text returns no results
    Given I navigate to the homepage
    When I click on Products menu
    And I search for product "invalidproduct12345"
    Then I should see the searched products section
    And the product list should be empty
