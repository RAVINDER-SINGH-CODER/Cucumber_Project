@tag
Feature:Verify the registration 

Background: 
      Given the user is on the Registration page
@tag1
 Scenario:verify all mandatory fields are displayed
    Then first name field is displayed
    And  last name field is displayed
    And email field is displayed
    And password field is displayed
    And subscribe toggle button is displayed
    And privacy policy toggle button is displayed
    And continue button is displayed

@tag2
 Scenario: verify first name input field is working 
 When  user enter "Ram" in first name input field
 Then entered text should be visible in the field
  
  
  