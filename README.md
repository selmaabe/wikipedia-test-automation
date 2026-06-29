# Wikipedia Test Automation Framework

A test automation framework built to validate Wikipedia's UI and API functionalities using industry-standard tools and best practices.

## 🛠️ Tech Stack

| Tool | Purpose |
|------|---------|
| Java 17 | Programming language |
| Selenium WebDriver 4 | UI test automation |
| RestAssured | API test automation |
| Cucumber / BDD | Behavior-driven test scenarios |
| TestNG | Test execution and assertions |
| Allure | Test reporting |
| Maven | Dependency management |
| GitHub Actions | CI/CD pipeline |

## 📁 Project Structure

```
src/
└── test/
    ├── java/
    │   └── com/wikipedia/
    │       ├── api/              # RestAssured API tests
    │       ├── pages/            # Page Object Model classes
    │       ├── runners/          # Cucumber test runner
    │       ├── stepdefinitions/  # Cucumber step definitions
    │       └── utils/            # Driver management utilities
    └── resources/
        └── features/             # BDD feature files (.feature)
```

## 🏗️ Design Patterns

- **Page Object Model (POM):** Each page is represented as a separate class, separating test logic from UI interactions.
- **Singleton Pattern:** `DriverManager` ensures a single WebDriver instance throughout the test suite, preventing unnecessary browser instances.
- **BDD (Behavior-Driven Development):** Test scenarios written in Gherkin syntax make tests readable by both technical and non-technical stakeholders.

## ✅ Test Scenarios

### UI Tests (Selenium + Cucumber)
- Verify Wikipedia homepage loads successfully
- Verify search box is visible on the homepage
- Search for a keyword and validate the result page heading

### API Tests (RestAssured)
- Verify an existing Wikipedia page returns HTTP 200
- Verify a non-existing page returns HTTP 404
- Verify the page title contains the expected keyword
- Verify the page summary is not empty

## 🚀 How to Run

### Prerequisites
- Java 17+
- Maven
- Chrome browser (Selenium Manager handles the driver automatically)

### Run all tests
```bash
mvn test
```

### Run only API tests
```bash
mvn test -Dtest=WikiApiTest
```

### Run only UI tests (Cucumber)
```bash
mvn test -Dtest=CucumberRunner
```

### Generate Allure report
```bash
mvn allure:serve
```

## 📊 Reporting

This project uses **Allure** for detailed test reporting. After running the tests, Allure result files are generated in the `allure-results/` directory. Use `mvn allure:serve` to open the interactive report in your browser.

## 🔄 CI/CD

GitHub Actions is configured to automatically run all tests on every push to the `main` branch. The pipeline ensures continuous validation of both UI and API test suites.
