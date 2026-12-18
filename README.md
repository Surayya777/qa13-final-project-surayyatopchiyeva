# QA13 Final Automation Project

## Project Description

This project contains automated UI and API tests
for https://automationexercise.com.

## Technologies

- Java
- Maven
- Selenium WebDriver
- TestNG
- REST Assured
- Postman
- Git and GitHub

## UI Tests

- User registration
- Login with valid credentials
- Login with invalid credentials (DataProvider)
- User logout
- Product search
- Add product to cart
- Remove product from cart

## API Tests

- Product list API tests
- Product search API tests
- Login verification
- Account creation and deletion

## Page Object Model (POM)

The Page Object Model design pattern is used
to separate page locators and actions from test logic.

## How to Run

1. Clone the repository.
2. Open the project in IntelliJ IDEA.
3. Reload Maven dependencies.
4. Configure TEST_EMAIL and TEST_PASSWORD
   environment variables.
5. Open testng.xml and click Run.

## Test Results

- Total test executions: 18
- UI: 10
- API: 8
- Passed: 18
- Failed: 0

![Test Results](./screenshots/test-results.png)