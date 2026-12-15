# Automation Exercise: UI and API Test Automation

Final project of the QA Automation course (DevHub Academy).
The project automates UI and API tests for https://automationexercise.com.

## Technologies
- Java 17+
- Maven
- Selenium WebDriver 4
- RestAssured
- TestNG
- Page Object Model

## Project structure
```
src/test/java
├── base     BaseTest (browser setup and teardown)
├── pages    Page Object classes
├── ui       UI tests
├── api      API tests
└── utils    helpers (test data, API helper, ad handler, config)
testng.xml   suite with separate UI and API blocks
```

## How to run
Run the whole suite from the terminal:
```
mvn clean test
```
Or in IntelliJ IDEA: right click `testng.xml` and select Run.

The browser is set in testng.xml (chrome).

## Automated tests

### UI tests (Selenium)
- Register a new user
- Login with valid credentials
- Login with invalid credentials
- Logout
- Register with an existing email
- Add a product to the cart
- Search products (data driven, 3 search words)
- View product details

### API tests (RestAssured)
- GET /productsList
- POST /productsList (unsupported method)
- GET /brandsList
- POST /searchProduct (data driven, 3 search words)
- POST /searchProduct without parameter
- Account scenario: createAccount, verifyLogin, verifyLogin with unknown user, getUserDetailByEmail, updateAccount, deleteAccount

## Notes
- Page Object Model is used: locators are private and tests contain no `findElement`.
- Explicit waits only, no `Thread.sleep()`.
- Every registration test uses a new unique email, which is written to the log.
- Ads are handled by opening pages by direct URL, blocking ad domains in Chrome and removing ad elements.
- The API returns HTTP 200 for most requests, so tests check both the HTTP status and `responseCode` in the body.
- Accounts created by tests are deleted after the tests.
- Add a product with quantity 4 and check the quantity in the cart
- Remove a product from the cart

## Test results
![Test results](screenshots/test-results.png)

## Author
Adela Mammadova