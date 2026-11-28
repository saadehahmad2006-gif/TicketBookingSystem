### **Ticket Booking System**

## 

**This repository contains the Ticket Booking System project developed for the Software Testing course.**

**The project demonstrates Test-Driven Development (TDD), Dependency Injection, unit testing, and the use of JUnit 5 and Mockito.**

## 

#### **Quick start**

#### **Requirements**

## 

**- Java 17 or later**

**- Maven 3.9 or later (Maven Wrapper is included)**

**- Git**

## 

**Check your installation:**

## 

**java -version**

**git --version**

## 

## 

**Run all tests using Maven Wrapper:**

## 

**Windows:**

**mvnw.cmd clean test**

## 

**Linux / macOS:**

**./mvnw clean test**

## 

## 

#### **Where to work**

## 

**- Production code: src/main/java/com/ticketbooking/ticketbookingsystem/**

**- Test code: src/test/java/com/ticketbooking/ticketbookingsystem/**

**- Build configuration: pom.xml**

**- Maven Wrapper configuration: .mvn/wrapper/**

## 

##### **Main classes and interfaces**

## 

**- BookingRequest: Represents a booking request and validates its data.**

**- BookingManager: Handles the booking process.**

**- BookingResult: Represents the result of a booking.**

**- IPaymentGateway: Interface for payment processing.**

**- INotificationService: Interface for sending booking confirmations.**

**- IEventRepository: Interface for checking event availability and saving bookings.**

## 

#### **Suggested workflow**

## 

**1. Review the project requirements.**

**2. Write tests before implementing new behavior (TDD).**

**3. Use Mockito to isolate dependencies during unit testing.**

**4. Commit meaningful changes using Git.**

**5. Run all tests before pushing changes to GitHub.**

**6. Keep the project documentation and submission files updated.**

## 

#### **Important**

## 

**- The project uses Java 17, JUnit 5, Mockito, and Maven.**

**- Dependencies are injected through the BookingManager constructor.**

**- Tests use mock objects instead of real external services.**

**- Do not commit passwords, tokens, private data, or build output.**

**- AI-assisted work must be reviewed, verified, and documented as required by the project specification.**

**- All team members should make meaningful commits using their own GitHub accounts.**

