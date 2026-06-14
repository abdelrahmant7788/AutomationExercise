Feature: Cart and Checkout
  As a logged in user
  I want to add products to cart and complete checkout
  So that I can purchase items

  Scenario: Verify that user can add product to cart and complete checkout
    Given I navigate to the homepage
    And I click on Signup Login button
    And I register a new account and log in
    When I navigate to the Products page
    And I hover over a product and click Add to Cart
    Then I should see the product added confirmation message
    When I click on View Cart
    Then I should see the cart page with items
    When I click on Proceed to Checkout
    Then I should see the delivery and billing address details
    When I enter a comment "Please deliver quickly" and click Place Order
    And I enter payment details and confirm
    Then I should see order placed successfully message

  Scenario: Verify checkout with empty cart is not possible
    Given I navigate to the homepage
    When I navigate to the Cart page directly
    Then the cart should be empty

  @new_negative
  Scenario: Verify checkout without login prompts login/signup modal
    Given I navigate to the homepage
    When I navigate to the Products page
    And I hover over a product and click Add to Cart
    And I click on View Cart
    And I click on Proceed to Checkout without login
    Then I should see the register or login popup modal

  @new_negative
  Scenario: Verify checkout with invalid payment details fails
    Given I navigate to the homepage
    And I click on Signup Login button
    And I register a new account and log in
    When I navigate to the Products page
    And I hover over a product and click Add to Cart
    And I click on View Cart
    And I click on Proceed to Checkout
    And I enter a comment "Testing empty payment" and click Place Order
    And I enter invalid payment details and confirm
    Then the order should not be placed successfully
