# Banking Risk Analytics System

## Overview
Banking Risk Analytics System is a Java-based backend application developed using Spring Boot to analyze banking data and identify potentially risky transactions.

The system uses banking customer, account, transaction, loan, and repayment data to evaluate risk based on predefined business rules.

## Technologies Used
- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- SQL
- Maven
- REST APIs

## Key Features
- Customer and account data management
- Banking transaction analysis
- Rule-based risk scoring
- Risk classification into Low, Medium, and High categories
- Loan and repayment data management
- Database operations using Spring Data JPA and Hibernate
- REST API-based backend architecture

## Risk Scoring
The application evaluates banking data using predefined risk conditions. Each satisfied condition contributes points to a risk score, which is used to classify the risk level as Low, Medium, or High.

## Architecture
The application follows a layered architecture:

- Controller Layer – Handles incoming API requests.
- Service Layer – Implements business logic and risk calculations.
- Repository Layer – Performs database operations using Spring Data JPA.
- Database Layer – Stores banking data in MySQL.

## Database
MySQL is used to store customer, account, transaction, loan, and repayment information.

## Configuration
1. Clone this repository.
2. Configure your MySQL database.
3. Open `src/main/resources/application.properties.example`.
4. Create your own `application.properties` using the example configuration.
5. Add your local database credentials.
6. Run the Spring Boot application.

**Note:** Never commit actual database passwords or secret keys to GitHub.

## Author
Developed as a Java Spring Boot project.
