@flightHome
Feature: Validate Flight HomePage 

Scenario:
Verify Search flight functionality
Given user is on flight home page and close popup
When user selects From and To places
When user enters departure date "6 May 2026"
When user clicks on search button
Then verify search result is displayed


Scenario Outline:
Verify Search flight and Compare Fares
Given user is on flight home page and close popup
When user selects places From "<origin>" and To "<destination>"
When user enters departure date "<date>"
When user clicks on search button
Then verify compare fares
Examples:
|origin|destination|date|
|BOM|BLR|8 May 2026|
