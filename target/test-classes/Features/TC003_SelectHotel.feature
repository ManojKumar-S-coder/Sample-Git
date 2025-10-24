Feature: Select Hotels in OMR Branch Hotel Application
  This feature verifies hotel selection functionality after searching and includes validation of navigation, alerts, and booking flow.

  Background: 
    Given User is on the OMR Branch hotel page
    When User enters "manojmani9786@gmail.com" and "Saravanan@975"
    Then User should verify success message after login "Welcome Manoj Kumar"
    When User searches hotel "Tamil Nadu", "Chennai", "Deluxe", "10/09/2025", "12/09/2025", "2 Rooms", "2 Adults" and "1 Child"
  
  
    Then User should verify after search hotel success message "Select Hotel"

  @SelectLastHotel
  Scenario: Select last hotel name and verify navigation to Book Hotel page
    When User saves the last hotel name and hotel price
    And User selects the last hotel and accepts the alert
    Then User should verify after select success message "Book Hotel"

  @SelectSecondFromLastHotel
  Scenario: Select second hotel from last and verify navigation to Book Hotel page
    When User saves the second from last hotel name and hotel price
    And User selects the second from last hotel and accepts the alert
    Then User should verify after select success message "Book Hotel"

  @SelectSecondHotelDismiss
  Scenario: Select the second hotel name and dismiss the alert
    When User saves the second hotel name and hotel price
    And User selects the second hotel and dismisses the alert
    Then User should verify after select success message "Select Hotel"
