# Event Management API – Rest Assured BDD Framework

## 📌 Overview
This project is the **Sprint 4 deliverable** for the Agile-Based QA Case Study.  
It automates the testing of the **Event Management System's Booking Service APIs** using:

- **Java 11**
- **Rest Assured**
- **Cucumber (BDD)**
- **TestNG**
- **Allure Reports**

The framework covers **two-step authentication** and complete CRUD flow for bookings as defined in the case study.

---

## 🛠 Project Structure

EventManagementAPI/
├── pom.xml # Maven dependencies
├── src
│ ├── main
│ │ ├── java
│ │ │ └── com.event.api
│ │ │ ├── core # Base config, request manager, auth manager
│ │ │ ├── clients # Booking API client
│ │ │ ├── models # (Optional) POJOs for payloads/responses
│ │ │ └── utils # Test data loader utilities
│ │ └── resources
│ │ ├── config.properties # Base URL, endpoints, credentials
│ │ └── log4j2.xml # Logging config
│ └── test
│ ├── java
│ │ └── com.event.api.tests
│ │ ├── runners # TestNG + Cucumber runner
│ │ ├── stepdefs # Step definitions for Cucumber
│ │ └── hooks # Hooks for setup/teardown
│ └── resources
│ ├── features # Gherkin feature files
│ └── testdata # Sample payloads (JSON/CSV)

yaml
Copy
Edit

---

## 🚀 How to Run

### 1. **Prerequisites**
- **Java 11+**
- **Maven 3.8+**
- Internet access to reach the Tekstac API endpoints.

### 2. **Clone the project**
```bash
git clone <repo-url>
cd EventManagementAPI
3. Run the tests
bash
Copy
Edit
mvn clean test
4. Generate Allure Report
bash
Copy
Edit
allure serve target/allure-results
This opens a browser with an interactive report.

📄 Configurations
src/main/resources/config.properties:

properties
Copy
Edit
base.url=https://webapps.tekstac.com
auth.login.path=/OAuthRestApi/webapi/auth/login
auth.token.path=/OAuthRestApi/webapi/auth/token
booking.base=/TrainAPI/BookingService
username=user1
password=pass123
accept=application/json
Update these values if your environment differs.

🧪 Test Scenarios
Auth API

Obtain valid access token using credentials.

Booking Service APIs

Add booking (POST, form data)

View all bookings (GET)

View booking by ID (GET)

View booking by train class (GET)

Delete booking by ID (DELETE)

Validate status codes & response body

📊 Reporting
Allure Reports: Generated in target/allure-results

To view:

bash
Copy
Edit
allure serve target/allure-results