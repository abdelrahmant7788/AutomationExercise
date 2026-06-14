# AutomationExercise - Graduation Project

A complete test automation framework for [AutomationExercise.com](https://automationexercise.com) built with **Java, Selenium WebDriver, TestNG, and Cucumber (BDD)**.

---

## Tech Stack

| Tool              | Version   | Purpose                          |
|-------------------|-----------|----------------------------------|
| Java              | 11+       | Programming Language             |
| Selenium WebDriver| 4.18.1    | Browser Automation               |
| TestNG            | 7.9.0     | Test Execution & Reporting       |
| Cucumber          | 7.15.0    | BDD Framework                    |
| WebDriverManager  | 5.7.0     | Auto Driver Management           |
| Maven             | 3.8+      | Build & Dependency Management    |

---

## Project Structure

```
AutomationExercise/
├── src/
│   └── test/
│       ├── java/
│       │   ├── pages/               # Page Object Model classes
│       │   │   ├── BasePage.java
│       │   │   ├── HomePage.java
│       │   │   ├── LoginPage.java
│       │   │   ├── RegisterPage.java
│       │   │   ├── ProductsPage.java
│       │   │   ├── ProductDetailPage.java
│       │   │   ├── CartPage.java
│       │   │   ├── CheckoutPage.java
│       │   │   ├── PaymentPage.java
│       │   │   ├── ContactUsPage.java
│       │   │   └── TestCasesPage.java
│       │   ├── stepDefinitions/     # Cucumber Step Definitions
│       │   │   ├── Hooks.java
│       │   │   ├── CommonSteps.java
│       │   │   ├── RegistrationSteps.java
│       │   │   ├── LoginSteps.java
│       │   │   ├── CartCheckoutSteps.java
│       │   │   ├── ContactUsSteps.java
│       │   │   └── ProductsSteps.java
│       │   ├── runners/
│       │   │   └── TestRunner.java  # Cucumber TestNG Runner
│       │   └── utils/               # Utility Classes
│       │       ├── DriverManager.java
│       │       ├── ConfigReader.java
│       │       ├── WaitHelper.java
│       │       ├── ScreenshotHelper.java
│       │       ├── AdBlockHelper.java
│       │       └── TestContext.java
│       └── resources/
│           ├── features/            # Cucumber Feature Files
│           │   ├── Registration.feature
│           │   ├── Login.feature
│           │   ├── CartAndCheckout.feature
│           │   ├── ContactUs.feature
│           │   └── Products.feature
│           └── config.properties    # Configuration File
├── pom.xml
├── testng.xml
└── README.md
```

---

## Test Scenarios Covered

| #  | Scenario                              |
|----|---------------------------------------|
| 1  | User Registration (dynamic email)     |
| 2  | Login with valid credentials          |
| 3  | Login with invalid credentials        |
| 4  | Logout                                |
| 5  | Add product to cart & checkout        |
| 6  | Contact Us form submission            |
| 7  | Test Cases page navigation            |
| 8  | View all products & product details   |
| 9  | Signup with existing email (negative) |
| 10 | Empty cart checkout (negative)        |
| 11 | Contact Us with empty form (negative) |
| 12 | Product search                        |

---

## Test Credentials

- **Username**: Dynamically generated per test run (e.g., `Abdelrahman_1717400000000`)
- **Email**: Dynamically generated per test run (e.g., `testuser_1717400000000@test.com`)
- **Password**: `Abdelrahman@2025`

Each scenario that requires login creates a fresh account automatically — no external dependencies.

---

## Key Features & Fixes

- **Ad Blocking**: Automatically removes Google Ads iframes and overlays that block element clicks
- **JS Click Fallback**: Uses JavaScript click when normal Selenium click is intercepted
- **Self-Contained Scenarios**: Each scenario registers its own account — no shared state between tests
- **Unique Step Definitions**: All Cucumber steps have unique patterns — no ambiguity errors
- **Dynamic Test Data**: Emails and names are generated with timestamps to avoid collisions
- **Thread-Safe**: Uses `ThreadLocal` for WebDriver and TestContext for parallel execution
- **Screenshot on Failure**: Automatically captures and attaches screenshots on test failure

---

## How to Run

### Prerequisites
- Java JDK 11+
- Maven 3.8+
- IntelliJ IDEA (recommended)
- Google Chrome installed

### Steps

1. **Clone / Open the project** in IntelliJ IDEA
2. **Let Maven resolve dependencies** (auto on first open)
3. **Run all tests:**
   ```bash
   mvn clean test
   ```
4. **Run specific feature:**
   ```bash
   mvn clean test -Dcucumber.filter.tags="@smoke"
   ```

### View Reports
After running, open:
```
target/cucumber-reports/cucumber.html
```

---

## Notes
- Screenshots are automatically captured on test failure under `target/screenshots/`
- WebDriverManager auto-downloads the correct ChromeDriver version
- Tests use `ThreadLocal<WebDriver>` for safe parallel execution
- Google Ads are automatically removed from pages before interaction
