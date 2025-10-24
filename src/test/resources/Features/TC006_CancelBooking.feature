
@Sanity
Feature: Hotel Booking and Cance; Order in OMR Branch Hotel Application
  This feature verifies hotel booking flows with different payment types (Card/UPI), 
  GST, special requests, and modifying check-in dates for existing bookings.

  Background: 
    Given User is on the OMR Branch hotel page
    When User enters "manojmani9786@gmail.com" and "Saravanan@975"
    Then User should verify success message after login "Welcome Manoj Kumar"

  Scenario Outline: Cancel the Created Order Id - Book hotel by card (credit card)
    When User searches hotel "<State>", "<City>", "<Room type>", "<Check in date>", "<Check out date>", "<No of Rooms>", "<No of Adults>" and "<No of Children>"
    Then User should verify after search hotel success message "Select Hotel"
    When User saves the last hotel name and hotel price
    And User selects the last hotel and accepts the alert
    Then User should verify after select success message "Book Hotel"
    When User adds Guest Details "<Select Salutation>","<First Name>","<Last Name>","<Mobile No.>" and "<Email>"
    And User adds GST Details "<Enter Registration No.>","<Enter Company Name>" and "<Enter Company Address>"
    And User adds Special Request "<Request>"
    And User enters payment details, proceed with Card Type "<Card Type>"
      | Select Card | Card No          | Card Name | Month | Year | CVV |
      | Visa        | 5555555555552223 | Manoj | July  | 2025 | 123 |
      | MasterCard  | 5555555555554444 | Manoj | July  | 2025 | 123 |
      | Amex        | 5555555555550000 | Manoj | July  | 2025 | 123 |
      | Discover    | 5555555555556666 | Manoj | July  | 2025 | 123 |
    Then User should verify booking confirmation message "Booking is Confirmed" and save the order ID
    And User should verify same selected hotel is booked or not
    When User navigates to My Booking page
    Then User should verify after navigate to My Booking page success message as "Bookings"
    When User searches the Order ID
    Then User should verify same booked Order ID is present or not
    And User should verify same booked Hotel Name is present or not
    And User should verify same booked Hotel Price is present or not
    When User should Cancel the new order ID
    Then User should verify after cancel booking success message "Your booking cancelled successfully"

    Examples: 
      | State | city | Room type | Check in date | Check out date | No of Room | No of Adults | No of Childs | Select Salutation | First Name | Last Name | Mobile No. | Email | Enter Registration No. | Enter Company Name | Enter Company Address | Request | Card Type |
      | Tamil Nadu | Chennai  | Deluxe | 2025-09-10 | 2025-09-20 | 3-Three | 2-Two | 1 |Mr | ManojKumar | Subbramanian | 7094740717  | manojmani9786@gmail.com         | 9043592058    | Greens Tech OMR Branch    | Thoraipakkam | Vallet Parking       | Debit Card |


  Scenario Outline: Cancel the Created Order Id - Book hotel by UPI ID
    When User searches hotel "<State>", "<City>", "<Room type>", "<Check in date>", "<Check out date>", "<No of Rooms>", "<No of Adults>" and "<No of Children>"
    Then User should verify after search hotel success message "Select Hotel"
    When User saves the last hotel name and hotel price
    And User selects the last hotel and accepts the alert
    Then User should verify after select success message "Book Hotel"
    When User adds Guest Details "<Select Salutation>","<First Name>","<Last Name>","<Mobile No.>" and "<Email>"
    And User adds GST Details "<Enter Registration No.>","<Enter Company Name>" and "<Enter Company Address>"
    And User adds Special Request "<Request>"
    And User enters UPI details "<upiId>" and clicks submit
    Then User should verify booking confirmation message "Booking is Confirmed" and save the order ID
    And User should verify same selected hotel is booked or not
    When User navigates to My Booking page
    Then User should verify after navigate to My Booking page success message as "Bookings"
    When User searches the Order ID
    Then User should verify same booked Order ID is present or not
    And User should verify same booked Hotel Name is present or not
    And User should verify same booked Hotel Price is present or not
    When User should Cancel the new order ID
    Then User should verify after cancel booking success message "Your booking cancelled successfully"

    Examples: 
      | State | city | Room type | Check in date | Check out date | No of Room | No of Adults | No of Childs | Select Salutation | First Name | Last Name | Mobile No. | Email | Enter Registration No. | Enter Company Name | Enter Company Address | Request | upiId |
      | Tamil Nadu | Chennai  | Deluxe | 2025-09-10 | 2025-09-20 | 3-Three | 2-Two | 1 |Mr | ManojKumar | Subbramanian | 7094740717  | manojmani9786@gmail.com         | 9043592058    | Greens Tech OMR Branch    | Thoraipakkam | Vallet Parking       | seleniumtraining@vbc |


  Scenario Outline: Cancel the Created Order Id - Book hotel by card (credit card) without special request and with GST
    When User searches hotel "<State>", "<City>", "<Room type>", "<Check in date>", "<Check out date>", "<No of Rooms>", "<No of Adults>" and "<No of Children>"
    Then User should verify after search hotel success message "Select Hotel"
    When User saves the last hotel name and hotel price
    And User selects the last hotel and accepts the alert
    Then User should verify after select success message "Book Hotel"
    When User adds Guest Details "<Select Salutation>","<First Name>","<Last Name>","<Mobile No.>" and "<Email>"
    And User adds GST Details "<Enter Registration No.>","<Enter Company Name>" and "<Enter Company Address>"
    And User enters payment details, proceed with Card Type "<Card Type>"
      | Select Card | Card No          | Card Name | Month | Year | CVV |
      | Visa        | 5555555555552223 | Manoj | July  | 2025 | 123 |
      | MasterCard  | 5555555555554444 | Manoj | July  | 2025 | 123 |
      | Amex        | 5555555555550000 | Manoj | July  | 2025 | 123 |
      | Discover    | 5555555555556666 | Manoj | July  | 2025 | 123 |
    Then User should verify booking confirmation message "Booking is Confirmed" and save the order ID
    And User should verify same selected hotel is booked or not
    When User navigates to My Booking page
    Then User should verify after navigate to My Booking page success message as "Bookings"
    When User searches the Order ID
    Then User should verify same booked Order ID is present or not
    And User should verify same booked Hotel Name is present or not
    And User should verify same booked Hotel Price is present or not
    When User should Cancel the new order ID
    Then User should verify after cancel booking success message "Your booking cancelled successfully"

    Examples: 
      | State | city | Room type | Check in date | Check out date | No of Room | No of Adults | No of Childs | Select Salutation | First Name | Last Name | Mobile No. | Email | Enter Registration No. | Enter Company Name | Enter Company Address | Card Type |
      | Tamil Nadu | Chennai  | Deluxe | 2025-09-10 | 2025-09-20 | 3-Three | 2-Two | 1 |Mr | ManojKumar | Subbramanian | 7094740717  | manojmani9786@gmail.com         | 9043592058    | Greens Tech OMR Branch    | Thoraipakkam | Debit Card | 



Scenario Outline: Cancel the Created Order Id - Book hotel by card (credit card) without special request and without GST
  When User searches hotel "<State>", "<City>", "<Room type>", "<Check in date>", "<Check out date>", "<No of Rooms>", "<No of Adults>" and "<No of Children>"
  Then User should verify after search hotel success message "Select Hotel"
  When User saves the last hotel name and hotel price
  And User selects the last hotel and accepts the alert
  Then User should verify after select success message "Book Hotel"
  When User adds Guest Details "<Select Salutation>","<First Name>","<Last Name>","<Mobile No.>" and "<Email>"
  And User enters payment details, proceed with Card Type "<Card Type>"
    | Select Card | Card No          | Card Name | Month | Year | CVV |
    | Visa        | 5555555555552223 | Manoj | July  | 2025 | 123 |
    | MasterCard  | 5555555555554444 | Manoj | July  | 2025 | 123 |
    | Amex        | 5555555555550000 | Manoj | July  | 2025 | 123 |
    | Discover    | 5555555555556666 | Manoj | July  | 2025 | 123 |
  Then User should verify booking confirmation message "Booking is Confirmed" and save the order ID
  And User should verify same selected hotel is booked or not
  When User navigates to My Booking page
  Then User should verify after navigate to My Booking page success message as "Bookings"
  When User searches the Order ID
  Then User should verify same booked Order ID is present or not
  And User should verify same booked Hotel Name is present or not
  And User should verify same booked Hotel Price is present or not
  When User should Cancel the new order ID
  Then User should verify after cancel booking success message "Your booking cancelled successfully"

Examples:
  | State | city | Room type | Check in date | Check out date | No of Room | No of Adults | No of Childs | Select Salutation | First Name | Last Name | Mobile No. | Email | Card Type |
  | Tamil Nadu | Chennai  | Deluxe | 2025-09-10 | 2025-09-20 | 3-Three | 2-Two | 1 |Mr | ManojKumar | Subbramanian | 7094740717  | manojmani9786@gmail.com | Debit Card | 

      
      
  

Scenario Outline: Cancel the Created Order Id - Book hotel by UPI ID without special request and with GST
  When User searches hotel "<State>", "<City>", "<Room type>", "<Check in date>", "<Check out date>", "<No of Rooms>", "<No of Adults>" and "<No of Children>"
  Then User should verify after search hotel success message "Select Hotel"
  When User saves the last hotel name and hotel price
  And User selects the last hotel and accepts the alert
  Then User should verify after select success message "Book Hotel"
  When User adds Guest Details "<Select Salutation>","<First Name>","<Last Name>","<Mobile No.>" and "<Email>"
  And User adds GST Details "<Enter Registration No.>","<Enter Company Name>" and "<Enter Company Address>"
  And User enters UPI details "<upiId>" and clicks submit
  Then User should verify booking confirmation message "Booking is Confirmed" and save the order ID
  And User should verify same selected hotel is booked or not
  When User navigates to My Booking page
  Then User should verify after navigate to My Booking page success message as "Bookings"
  When User searches the Order ID
  Then User should verify same booked Order ID is present or not
  And User should verify same booked Hotel Name is present or not
  And User should verify same booked Hotel Price is present or not
  When User should Cancel the new order ID
  Then User should verify after cancel booking success message "Your booking cancelled successfully"

Examples:
  | State | city | Room type | Check in date | Check out date | No of Room | No of Adults | No of Childs | Select Salutation | First Name | Last Name | Mobile No. | Email | Enter Registration No. | Enter Company Name | Enter Company Address | upiId |
  | Tamil Nadu | Chennai  | Deluxe | 2025-09-10 | 2025-09-20 | 3-Three | 2-Two | 1 |Mr | ManojKumar | Subbramanian | 7094740717  | manojmani9786@gmail.com         | 9043592058    | Greens Tech OMR Branch    | Thoraipakkam | seleniumtraining@vbc |


Scenario Outline: Cancel the Created Order Id - Book hotel by UPI ID without special request and without GST
  When User searches hotel "<State>", "<City>", "<Room type>", "<Check in date>", "<Check out date>", "<No of Rooms>", "<No of Adults>" and "<No of Children>"
  Then User should verify after search hotel success message "Select Hotel"
  When User saves the last hotel name and hotel price
  And User selects the last hotel and accepts the alert
  Then User should verify after select success message "Book Hotel"
  When User adds Guest Details "<Select Salutation>","<First Name>","<Last Name>","<Mobile No.>" and "<Email>"
  And User enters UPI details "<upiId>" and clicks submit
  Then User should verify booking confirmation message "Booking is Confirmed" and save the order ID
  And User should verify same selected hotel is booked or not
  When User navigates to My Booking page
  Then User should verify after navigate to My Booking page success message as "Bookings"
  When User searches the Order ID
  Then User should verify same booked Order ID is present or not
  And User should verify same booked Hotel Name is present or not
  And User should verify same booked Hotel Price is present or not
  When User should Cancel the new order ID
  Then User should verify after cancel booking success message "Your booking cancelled successfully"

Examples:
  | State | city | Room type | Check in date | Check out date | No of Room | No of Adults | No of Childs | Select Salutation | First Name | Last Name | Mobile No. | Email | upiId |
  | Tamil Nadu | Chennai  | Deluxe | 2025-09-10 | 2025-09-20 | 3-Three | 2-Two | 1 |Mr | ManojKumar | Subbramanian | 7094740717  | manojmani9786@gmail.com         | seleniumtraining@vbc |
      
      
      
      
      
      

Scenario Outline: Cancel the Created Order Id - Book hotel by UPI ID with special request and without GST
  When User searches hotel "<State>", "<City>", "<Room type>", "<Check in date>", "<Check out date>", "<No of Rooms>", "<No of Adults>" and "<No of Children>"
  Then User should verify after search hotel success message "Select Hotel"
  When User saves the last hotel name and hotel price
  And User selects the last hotel and accepts the alert
  Then User should verify after select success message "Book Hotel"
  When User adds Guest Details "<Select Salutation>","<First Name>","<Last Name>","<Mobile No.>" and "<Email>"
  And User adds Special Request "<Request>"
  And User enters UPI details "<upiId>" and clicks submit
  Then User should verify booking confirmation message "Booking is Confirmed" and save the order ID
  And User should verify same selected hotel is booked or not
  When User navigates to My Booking page
  Then User should verify after navigate to My Booking page success message as "Bookings"
  When User searches the Order ID
  Then User should verify same booked Order ID is present or not
  And User should verify same booked Hotel Name is present or not
  And User should verify same booked Hotel Price is present or not
  When User should Cancel the new order ID
  Then User should verify after cancel booking success message "Your booking cancelled successfully"

Examples:
  | State | city | Room type | Check in date | Check out date | No of Room | No of Adults | No of Childs | Select Salutation | First Name | Last Name | Mobile No. | Email | Request | upiId |
  | Tamil Nadu | Chennai  | Deluxe | 2025-09-10 | 2025-09-20 | 3-Three | 2-Two | 1 |Mr | ManojKumar | Subbramanian | 7094740717  | manojmani9786@gmail.com | Vallet Parking | seleniumtraining@vbc |
      

Scenario Outline: Cancel the existing Order ID
  When User navigates to My Booking page
  Then User should verify after navigate to My Booking page success message as "Bookings"
  When User should Cancel the existing order ID "<orderID>"
  Then User should verify after cancel booking success message "Your booking cancelled successfully"

Examples:
  | User name      | password      | orderID |
  | manojmani9786@gmail.com   | Saravanan@975    | 12345   |
  
  
@Book

Scenario Outline: Cancel the first Order ID
  When User navigates to My Booking page
  Then User should verify after navigate to My Booking page success message as "Bookings"
  When User should Cancel the first order ID
  Then User should verify after cancel booking success message "Your booking cancelled successfully"

Examples:
  | User name      | password      |
  | manojmani9786@gmail.com    | Saravanan@975    |
  
      
@Book

Scenario Outline: Cancel the last Order ID
  When User navigates to My Booking page
  Then User should verify after navigate to My Booking page success message as "Bookings"
  When User should Cancel the last order ID
  Then User should verify after cancel booking success message "Your booking cancelled successfully"

Examples:
  | User name      | password      |
  | manojmani9786@gmail.com   | Saravanan@975    |
      
      
      
      
      
      
      
      