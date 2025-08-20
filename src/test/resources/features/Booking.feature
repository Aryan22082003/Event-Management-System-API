@API
Feature: Test Booking Service API

  Background:
	Given Get the valid access token

  @Positive @AddBooking
  Scenario Outline: Add a new booking
    When I send a POST request to "/TrainAPI/BookingService/addBooking" with the following details "<bookingId>", "<bookingDate>", "<departCity>", "<arrivalCity>", "<passengerCount>", "<trainName>", "<passengerName>", "<trainClass>", "<ticketType>"
    Then the status code should be 200
    And the response list should contain the passenger "<passengerName>"

    Examples:
| bookingId      | bookingDate | departCity | arrivalCity | passengerCount | trainName      | passengerName | trainClass | ticketType |
| 1501           | 01/01/2022  | Coimbatore | Chennai     | 3              | ChennaiExpress | Sam           | ThirdAC    | GENERAL    |
| 3501           | 01/01/2025  | Mumbai 	| Chennai     | 7              | ChennaiExpress | Aryan         | ThirdAC    | GENERAL    |

  @Positive @ViewBookingList
  Scenario: View the list of all bookings
    When I send a GET request to "/TrainAPI/BookingService/viewBookingList"
    Then the status code should be 200
    And the response list should not be empty

  @Positive @ViewBookingById
  Scenario: View a booking by a valid ID
    When I send a GET request to "/TrainAPI/BookingService/viewBookingById/1001"
    Then the status code should be 200
    And the response body should have passenger name "Rakesh"

  @Positive @ViewBookingByClass
  Scenario: View bookings by train class
    When I send a GET request to "/TrainAPI/BookingService/viewBookingByClass?trainClass=SLEEPER"
    Then the status code should be 200
    And all bookings in the response should be for the "SLEEPER" class

  @Positive @DeleteBooking
  Scenario: Delete an existing booking by ID
    When I send a DELETE request to "/TrainAPI/BookingService/deleteBookingById/1501"
    Then the status code should be 200

#Fails as the form gets submitted with incomplete details
  @Negative @AddNegativeBooking
 Scenario: Attempt to add a booking with missing required fields
    When I send a POST request to "/TrainAPI/BookingService/addBooking" with incomplete details:
     | passengerName | trainClass | ticketType |
      | Sam           | ThirdAC    | GENERAL    |
  Then the status code should be 400


  @Negative @ViewNegativeBookingById
  Scenario: Attempt to view a booking with a non-existent ID
    When I send a GET request to "/TrainAPI/BookingService/viewBookingById/9999"
    Then the status code should be 204
    
    
    
    
    