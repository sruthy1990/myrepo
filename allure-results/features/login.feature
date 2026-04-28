@login
Feature:
Login functionality of registered user

Scenario: login via email and password  
Given user is on home page
When user click on login
And user enters email "sruthyvsunil@gmail.com" and password "Venus123!"
Then user is successfully logged in