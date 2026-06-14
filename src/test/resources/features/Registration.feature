Feature: User Registration
  As a new user
  I want to register on AutomationExercise
  So that I can access all site features

  Scenario: Verify that user can register successfully
    Given I navigate to the homepage
    When I click on Signup Login button
    And I enter a unique name and email in the Signup section
    And I click on Signup button
    And I fill all required fields with valid details
    And I click on Create Account button
    Then I should see the account created message "ACCOUNT CREATED!"

  Scenario: Verify that signup fails with existing email
    Given I navigate to the homepage
    When I click on Signup Login button
    And I enter a unique name and email in the Signup section
    And I click on Signup button
    And I fill all required fields with valid details
    And I click on Create Account button
    And I click Continue button after account creation
    And I click on Logout button
    And I enter the same registered email in the Signup section
    And I click on Signup button
    Then I should see the email already exists error message
