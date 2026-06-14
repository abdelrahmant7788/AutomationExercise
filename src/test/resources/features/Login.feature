Feature: User Login
  As a registered user
  I want to log in to AutomationExercise
  So that I can access my account

  Scenario: Verify that registered user can log in successfully
    Given I navigate to the homepage
    When I click on Signup Login button
    And I register a new account and log in
    Then I should see Logged in as text with my username

  Scenario: Verify that login fails with incorrect credentials
    Given I navigate to the homepage
    When I click on Signup Login button
    And I enter valid email "wrong_email@test.com" and password "WrongPass123"
    And I click on Login button
    Then I should see incorrect credentials error message

  Scenario: Verify that user can logout successfully
    Given I navigate to the homepage
    When I click on Signup Login button
    And I register a new account and log in
    And I click on Logout button
    Then I should be redirected to the Login Signup page
