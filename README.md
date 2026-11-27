## **Ticket** **Booking** **System**





##### **Project description**



A simple ticket booking system developed by java as part of the software testing course.



The system allows customers to book tickets for events, and the system check event availability, process payments, save bookings, and send booking confirmations.







##### **Technologies used**



Java.



JUnit 5.



Mockito.



Maven.



Git and GitHub.







##### **Structure of project**



Classes and interfaces :



1. BookingRequest.



2\. BookingManager.



3\. BookingResult.



4\. IPaymentGateway.



5\. INotificationService.



6\. IEventRepository.







##### **Booking workflow**



1\. Validate the booking request.



2\. Check whether the event is sold out.



3\. Calculate the total booking amount.



4\. Process the payment.



5\. Save the booking if payment succeeds.



6\. Send a confirmation notification.



7\. Return the booking result with the transaction ID.



The booking is not completed if the request is invalid or the event is sold out or payment fails.







##### **Running the Tests**



Run all tests on Windows using Maven Wrapper:



mvnw.cmd clean test



On Linux or macOS, use:



./mvnw clean test



##### **Testing**



Use :



1. JUnit 5 for automated unit testing.



2\. Mockito for mocking external dependencies.



3\. Parameterized tests for validating multiple invalid booking requests.



4\. Interaction verification to ensure dependencies are called correctly.

