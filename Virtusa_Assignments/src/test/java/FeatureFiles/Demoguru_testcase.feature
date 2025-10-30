Feature: Launch Demoguru99 application and book flight

  Scenario: Enter trip type and number of passengers to book flight
    Given user is on "demoguru_url" home page
    And user selects the "tripType" and "numberOfPassengers"
    And user click on continue button and verifies the message "After flight finder - No Seats Avaialble"
    
    