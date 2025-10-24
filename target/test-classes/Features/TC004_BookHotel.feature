Feature: Book Hotels in OMR Branch Hotel Application
  This feature verifies different hotel booking flows including GST, card/UPI payments, error validations, and special requests.

  Background: 
    Given User is on the OMR Branch hotel page
    When User enters "manojmani9786@gmail.com" and "Saravanan@975"
    Then User should verify success message after login "Welcome Manoj Kumar"
    When User searches hotel "Tamil Nadu", "Chennai", "Deluxe", "10/09/2025", "12/09/2025", "2 Rooms", "2 Adults" and "1 Child"
    Then User should verify after search hotel success message "Select Hotel"
    When User saves the last hotel name and hotel price
    And User selects the last hotel and accepts the alert
    Then User should verify after select success message "Book Hotel"

  @BookWithGSTCardWithRequest
  Scenario Outline: Book hotel including GST - Card (credit card) - With special request
   When User adds Guest Details "<Select Salutation>","<First Name>","<Last Name>","<Mobile No.>" and "<Email>"
    And User adds GST Details "<Enter Registration No.>","<Enter Company Name>" and "<Enter Company Address>"
    And User adds Special Request "<Request>"
    And User enters payment details, proceed with Card Type "<CardType>"
      | Select Card | Card No          | Card Name | Month | Year | CVV |
      | Visa        | 5555555555552223 | Manoj | July  | 2025 | 123 |
      | MasterCard  | 5555555555554444 | Manoj | July  | 2025 | 123 |
      | Amex        | 5555555555550000 | Manoj | July  | 2025 | 123 |
      | Discover    | 5555555555556666 | Manoj | July  | 2025 | 123 |
    Then User should verify booking confirmation message "Booking is Confirmed" and save the order ID
    And User should verify same selected hotel is booked or not

    Examples: 
      | SelectSalutation | FirstName | LastName | MobileNo   | Email         | GSTNo    | CompanyName    | CompanyAddress | Request       | CardType |
      | Mr | ManojKumar | Subbramanian | 7094740717  | manojmani9786@gmail.com         | 9043592058    | Greens Tech OMR Branch    | Thoraipakkam | Vallet Parking       | Debit Card |

  @BookWithGSTCardWithoutRequest
  Scenario Outline: Book hotel including GST - Card (credit card) - Without special request
    When User adds Guest Details "<Select Salutation>","<First Name>","<Last Name>","<Mobile No.>" and "<Email>"
    And User adds GST Details "<Enter Registration No.>","<Enter Company Name>" and "<Enter Company Address>"
    And User enters payment details, proceed with Card Type "<CardType>"
      | Select Card | Card No          | Card Name | Month | Year | CVV |
      | Visa        | 5555555555552223 | Manoj | July  | 2025 | 123 |
      | MasterCard  | 5555555555554444 | Manoj | July  | 2025 | 123 |
      | Amex        | 5555555555550000 | Manoj | July  | 2025 | 123 |
      | Discover    | 5555555555556666 | Manoj | July  | 2025 | 123 |
    Then User should verify booking confirmation message "Booking is Confirmed" and save the order ID
    And User should verify same selected hotel is booked or not

    Examples: 
      | SelectSalutation | FirstName | LastName | MobileNo   | Email         | GSTNo    | CompanyName | CompanyAddress | CardType   |
      |  Mr| ManojKumar | Subbramanian | 7094740717   | manojmani9786@gmail.com         | 9043592058    | Greens Tech OMR Branch | Thoraipakkam | Debit Card   |

  @BookWithoutGSTCardWithRequest
  Scenario Outline: Book hotel without GST - Card (credit card) - With special request
    When User adds Guest Details "<Select Salutation>","<First Name>","<Last Name>","<Mobile No.>" and "<Email>"
    And User adds Special Request "<Request>"
    And User enters payment details, proceed with Card Type "<CardType>"
      | Select Card | Card No          | Card Name | Month | Year | CVV |
      | Visa        | 5555555555552223 | Manoj | July  | 2025 | 123 |
      | MasterCard  | 5555555555554444 | Manoj | July  | 2025 | 123 |
      | Amex        | 5555555555550000 | Manoj | July  | 2025 | 123 |
      | Discover    | 5555555555556666 | Manoj | July  | 2025 | 123 |
    Then User should verify booking confirmation message "Booking is Confirmed" and save the order ID
    And User should verify same selected hotel is booked or not

    Examples: 
      | SelectSalutation | FirstName | LastName | MobileNo   | Email        | Request    | CardType |
      | Mr | ManojKumar | Subbramanian | 7094740717   | manojmani9786@gmail.com        | Vallet Parking    | Debit Card |

  @BookWithoutGSTCardWithoutRequest
  Scenario Outline: Book hotel without GST - Card (credit card) - Without special request
    When User adds Guest Details "<Select Salutation>","<First Name>","<Last Name>","<Mobile No.>" and "<Email>"
    And User enters payment details, proceed with Card Type "<CardType>"
      | Select Card | Card No          | Card Name | Month | Year | CVV |
      | Visa        | 5555555555552223 | Manoj | July  | 2025 | 123 |
      | MasterCard  | 5555555555554444 | Manoj | July  | 2025 | 123 |
      | Amex        | 5555555555550000 | Manoj | July  | 2025 | 123 |
      | Discover    | 5555555555556666 | Manoj | July  | 2025 | 123 |
    Then User should verify booking confirmation message "Booking is Confirmed" and save the order ID
    And User should verify same selected hotel is booked or not

    Examples: 
      | SelectSalutation | FirstName | LastName | MobileNo   | Email          | CardType |
      | Mr | ManojKumar | Subbramanian | 7094740717   | manojmani9786@gmail.com          | Debit Card |

  @BookWithoutFieldsCardError
  Scenario Outline: Book hotel without entering any field - Card error validations
    When User adds Guest Details "<Select Salutation>","<First Name>","<Last Name>","<Mobile No.>" and "<Email>"
    And User adds GST Details "<Enter Registration No.>","<Enter Company Name>" and "<Enter Company Address>"
    And User adds Special Request "<Request>"
    And User clicks credit card
    And User clicks submit without entering payment details
    Then User should verify after payment details error message "Please select your card type", "Please select your card", "Please provide your card number","Please provide name on your card", "Please provide your Card Expiry Date" and "Please provide your Card's security code"

    Examples: 
      | SelectSalutation | FirstName | LastName | MobileNo   | Email         | GSTNo    | CompanyName | CompanyAddress | Request        |
      |  Mr| ManojKumar | Subbramanian | 7094740717   | manojmani9786@gmail.com         | 9043592058    | Greens Tech OMR Branch | Thoraipakkam | Vallet Parking |

  @BookWithGSTUpiWithRequest
  Scenario Outline: Book hotel including GST - UPI - With special request
    When User adds Guest Details "<Select Salutation>","<First Name>","<Last Name>","<Mobile No.>" and "<Email>"
    And User adds GST Details "<Enter Registration No.>","<Enter Company Name>" and "<Enter Company Address>"
    And User adds Special Request "<Request>"
    And User enters UPI details "<UPIId>" and clicks submit
    Then User should verify booking confirmation message "Booking is Confirmed" and save the order ID
    And User should verify same selected hotel is booked or not

    Examples: 
      | SelectSalutation | FirstName | LastName | MobileNo   | Email        | GSTNo    | CompanyName | CompanyAddress | Request       | UPIId   |
      |  Mr| ManojKumar | Subbramanian | 7094740717   | manojmani9786@gmail.com | 9043592058    | Greens Tech OMR Branch | Thoraipakkam | Debit Card   | seleniumtraining@vbc  |

  @BookWithGSTUpiWithoutRequest
  Scenario Outline: Book hotel including GST - UPI - Without special request
    When User adds Guest Details "<Select Salutation>","<First Name>","<Last Name>","<Mobile No.>" and "<Email>"
    And User adds GST Details "<Enter Registration No.>","<Enter Company Name>" and "<Enter Company Address>"
    And User enters UPI details "<UPIId>" and clicks submit
    Then User should verify booking confirmation message "Booking is Confirmed" and save the order ID
    And User should verify same selected hotel is booked or not

    Examples: 
      | SelectSalutation | FirstName | LastName | MobileNo   | Email         | GSTNo    | CompanyName | CompanyAddress | UPIId    |
      |  Mr| ManojKumar | Subbramanian | 7094740717   | manojmani9786@gmail.com | 9043592058    | Greens Tech OMR Branch | Thoraipakkam | seleniumtraining@vbc  |


  @BookWithoutGSTUpiWithRequest
  Scenario Outline: Book hotel without GST - UPI - With special request
    When User adds Guest Details "<Select Salutation>","<First Name>","<Last Name>","<Mobile No.>" and "<Email>"
    And User adds Special Request "<Request>"
    And User enters UPI details "<UPIId>" and clicks submit
    Then User should verify booking confirmation message "Booking is Confirmed" and save the order ID
    And User should verify same selected hotel is booked or not

    Examples: 
      | SelectSalutation | FirstName | LastName | MobileNo   | Email         | Request     | UPIId    |
      |  Mr| ManojKumar | Subbramanian | 7094740717   | manojmani9786@gmail.com |Vallet Parking | seleniumtraining@vbc  |


  @BookWithoutGSTUpiWithoutRequest
  Scenario Outline: Book hotel without GST - UPI - Without special request
    When User adds Guest Details "<Select Salutation>","<First Name>","<Last Name>","<Mobile No.>" and "<Email>"
    And User enters UPI details "<UPIId>" and clicks submit
    Then User should verify booking confirmation message "Booking is Confirmed" and save the order ID
    And User should verify same selected hotel is booked or not

    Examples: 
      | SelectSalutation | FirstName | LastName | MobileNo   | Email         | UPIId    |
      |  Mr| ManojKumar | Subbramanian | 7094740717   | manojmani9786@gmail.com | seleniumtraining@vbc  |

  @BookWithoutFieldsUpiError
  Scenario Outline: Book hotel without entering any field - UPI error validation
    When User adds Guest Details "<Select Salutation>","<First Name>","<Last Name>","<Mobile No.>" and "<Email>"
    And User adds GST Details "<Enter Registration No.>","<Enter Company Name>" and "<Enter Company Address>"
    And User adds Special Request "<Request>"
    And User clicks UPI
    And User clicks submit without entering payment details
    Then User should verify after payment details error message "Please provide your UPI ID"

    Examples: 
      | SelectSalutation | FirstName | LastName | MobileNo   | Email          | GSTNo    | CompanyName | CompanyAddress | Request    |
            | Mr | ManojKumar | Subbramanian | 7094740717  | manojmani9786@gmail.com         | 9043592058    | Greens Tech OMR Branch    | Thoraipakkam | Vallet Parking | 

