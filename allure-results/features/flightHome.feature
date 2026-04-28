@flightHome

Feature:
Home Page of FlightBooking Site

Scenario: Verify home page of Flight Booking Site 
Given user is on home page and close the popup
When user selects From and To Places
And user selects Departure date and search flights
Then verify search results of flights displayed