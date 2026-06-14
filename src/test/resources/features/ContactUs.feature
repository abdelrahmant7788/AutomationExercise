Feature: Contact Us Form
  As a user
  I want to submit the Contact Us form
  So that I can send a message to the support team

  Scenario: Verify user can submit the Contact Us form successfully
    Given I navigate to the homepage
    When I click on Contact Us menu
    And I fill the contact form with name "Abdelrahman" email "abdelrahman@test.com" subject "Test Subject" and message "This is a test message"
    And I click Submit button and accept the alert
    Then I should see contact us success message

  Scenario: Verify Contact Us form with empty fields fails gracefully
    Given I navigate to the homepage
    When I click on Contact Us menu
    And I click Submit button without filling the form
    Then the form should not be submitted
