@tag
Feature:Verify the login functionality

@tag1
Scenario: Verify all fields are present
Given  must navigate to login page
Then email input field is present
And password input field is present
And Forgotten Password is present
And login button is present


@tag2
Scenario: unsuccessful login with valid email and invalid password
Given must navigate to login page
When enter valid email in email input field
When enter invalid password in password input field
When click the login button
Then error message should pop up


@tag3
Scenario: unsuccessful login with invalid email and valid password
Given must navigate to login page
When enter invalid email in email input field
When enter valid password in password input field
When click the login button
Then error message should pop up

@tag6
Scenario: unsuccessful login with invalid email and invalid password
Given must navigate to login page
When enter invalid email in email input field
When enter invalid password in password input field
When click the login button
Then error message should pop up

@tag7
Scenario: Verify the error message pop up for incorrect credentials
Given must navigate to login page
When enter incorrect email in email input field
When enter incorrect password in password input field
When click the login button
Then error message should pop up

@tag8
Scenario:Verify unsuccessful login on empty email and empty password field
Given must navigate to login page
When click the login button
Then error message should pop up


@tag7
Scenario:Verify the error message appears when both field are left blank
Given must navigate to login page
When click the login button
Then error message should pop up

@tag8
Scenario:Verify unsuccessful login on empty email  and valid password field
Given must navigate to login page
When enter correct password in password input field
When click the login button
Then error message should pop up

@tag9
Scenario:Verify unsuccessful login on valid email and empty password field
Given must navigate to login page
When enter correct email in email input field
When click the login button
Then error message should pop up

@tag10
Scenario:validate correct message appears in error message
Given must navigate to login page
When enter incorrect email in email input field
When enter incorrect password in password input field
When click the login button
Then error message "" should pop up

@tag11
Scenario:check "Forgot Password" link successfully redirect to Password Recovery page
Given must navigate to login page
When click the "Forgot Password" link 
Then "Password Recovery" page should open

@tag12
Scenario:Verify error message  when incorrect email is entered on Password Recovery page
Given must navigate to login page
When enter incorrect email in email input field
When click the recovery button
Then error message should pop up

@tag13
Scenario:Verify error message pop up when email field is left blank on Password Recovery page

@tag14
Scenario:/verify password recovery email is delivered successfully to registered email

@tag15
Scenario:

@tag16
Scenario:Verify successful password recovery

@tag17 
Scenario:Verify system denies access when using deprecated credentials after successful password reset

@tag18
Scenario:successful login with valid email and valid password