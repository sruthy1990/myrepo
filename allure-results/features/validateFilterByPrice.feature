@pricefilter
Feature: Validate   price by filter Functionality


Scenario Outline:
Validating price by filter is working correcty
Given user is on home page
When user click on login
And user enters email "sruthyvsunil@gmail.com" and password "Venus123!"
Then user is successfully logged in
Given user is on search screen
When dropdown Filter by price is clicked
And Range <range> is selected
Then price is validated

Examples:
|range|
|"Below ₹60"|
|"₹60 - ₹70"|
|"Above ₹70"|