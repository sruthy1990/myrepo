@addCart
Feature: Validate add to cart functioality 

Scenario:
Validate add to cart feature when user has cleared filters
Given user is on home page
When user click on login
And user enters email "sruthyvsunil@gmail.com" and password "Venus123!"
Then user is successfully logged in
Given user is on the search page andclear filter is applied
When  user search flower "Rose" amd quantity "3"
Then validate correct item is added
And validate correct item quantity
