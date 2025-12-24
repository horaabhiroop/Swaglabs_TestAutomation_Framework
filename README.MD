# SwagLabs — Test Automation Suite

This repository contains an automated test suite for the SwagLabs demo web application built with Java, Selenium WebDriver, TestNG and Maven. The project follows a Page Object pattern and includes test data, report generation, and utilities to simplify running tests locally or on CI.

---

## Table of contents

- Overview
- Quick prerequisites
- Project layout
- Setup (IDE + local)
- Run tests (commands)
- Running a single test / test suite
- Configuration and test data
- Reports and logs
- Useful developer notes
- Troubleshooting
- Contributing
- License

---

## Overview

- Language: Java 17
- Build: Maven
- Test framework: TestNG
- Browser automation: Selenium WebDriver 4.38.0
- Reporting: ExtentReports 5.0.9 / TestNG reports
- Test Data: YAML-based (SnakeYAML)

This suite implements a Page Object Model (POM) with a `DriverFactory`/`BrowserFactory` to create WebDriver instances and `PageObjectManager` to manage page object lifecycle. The framework includes utility classes for waits, reporting, and configuration management. Tests and data live under `src/test/java` and `src/main/resources/testdata` respectively.

## Quick prerequisites

- Java JDK 17 or later installed and JAVA_HOME set.
- Apache Maven 3.6+ installed (3.8+ recommended).
- A browser driver for the browser you plan to run tests on (for local runs). ChromeDriver is the most common option; ensure its version matches your installed Chrome.
- Recommended: IntelliJ IDEA for development.

## Project layout (important files/folders)

- `pom.xml` — Maven project file and dependency list
- `src/main/java` — framework code (driver factory, page objects, utilities)
  - `driverfactory` — `DriverFactory`, `BrowserFactory` (thread-safe driver management)
  - `pageobjects` — `LoginPage`, `ProductsPage`, `CartPage`, `OverviewPage`, `ThankyouPage`
  - `managers` — `PageObjectManager` (manages all page objects with lazy initialization)
  - `utils` — `WaitUtil`, `PropReader`, `ConfigLoader`, `ReportUtil`, `CONSTANTS`
  - `reportfactory` — Extent report helpers (`ExtentFactory`, `ExtentReportSetup`)
  - `datamodel` — test data models (`Credentials`, `UserDetails`, `UserTestData`)
  - `basepage` — `AbstractBasePage` (base class for all page objects)
  - `listeners` — `ReportListener` (TestNG listener for ExtentReports)
- `src/main/resources` — `config.properties`, `testdata` (yml)
- `src/test/java` — TestNG test classes (test suites)
  - `basetest` — `TestBase` (base test class with setup/teardown)
  - `alltests` — Test classes
- `testng.xml` — TestNG suite configuration
- `Reports/` — generated HTML execution reports from the framework (runtime)
- `target/surefire-reports/` — Maven/TestNG generated reports after `mvn test`

## Setup (IDE + local)

### For Eclipse IDE:

1. **Import the project**: File > Import > Maven > Existing Maven Projects > Browse to project root > Finish
2. **Set Java Build Path**: Right-click project > Properties > Java Build Path > Libraries > Ensure JDK 17+ is configured
3. **Install TestNG plugin** (if not installed): Help > Eclipse Marketplace > Search "TestNG" > Install
4. **Install M2E plugin** (if not installed): Help > Eclipse Marketplace > Search "Maven Integration for Eclipse" > Install
5. **Update Maven project**: Right-click project > Maven > Update Project (check "Force Update of Snapshots/Releases")
6. **Download browser driver**: Ensure ChromeDriver/GeckoDriver/EdgeDriver is in your system PATH or project directory

### For IntelliJ IDEA:

1. Open the project: File > Open > select the project's `pom.xml` or project root.
2. Set Project SDK to an installed JDK (17+): File > Project Structure > Project SDK.
3. Enable Maven auto-import if prompted.
4. Ensure `JAVA_HOME` points to the same JDK used by IntelliJ and Maven.
5. Download the appropriate browser driver (ChromeDriver, GeckoDriver, or EdgeDriver).

## How to run tests

### Running Tests in Eclipse IDE:

**Option 1: Run via TestNG XML file**
1. Right-click on `testng.xml` in Project Explorer
2. Select **Run As** → **TestNG Suite**
3. Tests will execute and reports will be generated in `Reports/` folder

**Option 2: Run via Test Class**
1. Open `src/test/java/alltests/SwagLabCheckoutTest.java`
2. Right-click on the class name or any test method
3. Select **Run As** → **TestNG Test**
4. Tests will execute and reports will be generated

**Option 3: Run via Maven (Terminal/Command Prompt)**
- Right-click project → **Run As** → **Maven build...**
- Enter goals: `clean test`
- Click **Run**

### Running Tests via Command Line (Maven):

Run all tests (default TestNG suites defined in `testng.xml`):

```bash
mvn clean test
```

Build package (runs tests by default):

```bash
mvn clean package
```

Skip tests while packaging:

```bash
mvn clean package -DskipTests
```

Show Maven dependency tree (helpful for resolving conflicts):

```bash
mvn dependency:tree
```

Run a single TestNG XML suite file (explicit):

```bash
mvn -Dtestng.suiteXmlFiles=testng.xml test
```

## Configuration and test data

### Configuration (`config.properties`)

The framework supports the following configuration options:

- `browser` — Browser type: `chrome` (default), `firefox`, or `edge`
- `isHeadless` — Run browser in headless mode: `true` or `false`
- `appUrl` — Application URL to test
- `timeout` — Timeout in seconds for WebDriver waits (default: 20)

Example:
```properties
browser=chrome
isHeadless=false
appUrl=https://www.saucedemo.com/
timeout=20
```

### Test Data

- `src/main/resources/testdata/testdata.yml` — YAML-based test data file
- The codebase contains datamodel classes (`datamodel`) to map test records:
  - `Credentials` — username and password
  - `UserDetails` — firstname, lastname, zipcode
  - `UserTestData` — root object containing credentials and user details

Edit `config.properties` to change the base URL, browser configuration, or timeout for local runs.

## Reports and artifacts

- Runtime Extent reports are written to the `Reports/` folder (e.g. `ExecutionReport_<timestamp>.html`).
- Maven/TestNG reports after `mvn test` are available under `target/surefire-reports/`.
- Console logs appear in the terminal where you run Maven; add or adjust logging in the framework if more verbose logs are needed.

Open the Extent HTML report in a browser to view a human-friendly test execution summary.

`ExecutionReport_21-12-2025 05-15-02.html` -> Sample Pass Report

`ExecutionReport_21-12-2025 04-51-32.html` -> Sample Fail Report (Supports Screenshots on failure)


## Useful developer notes

### Framework Architecture

- **Page Objects**: Located in `src/main/java/pageobjects`, all extend `AbstractBasePage` and are managed by `PageObjectManager` using lazy initialization pattern.
- **Driver Management**: `BrowserFactory` creates WebDriver instances based on configuration. `DriverFactory` provides thread-safe driver management using ThreadLocal for parallel execution support.
- **Utilities**:
  - `WaitUtil` — Reusable wait methods (waitForElementToBeVisible, waitForElementToBeClickable, etc.)
  - `PropReader` — Reads configuration from `config.properties`
  - `ConfigLoader` — Loads test data from YAML files
  - `ReportUtil` — Logging and screenshot utilities for ExtentReports
  - `CONSTANTS` — Framework constants with configurable timeout
- **Reporting**: `ReportListener` implements TestNG's `ITestListener` to generate ExtentReports with automatic screenshot capture on test failures.
- **Test Data**: `datamodel/` contains POJO classes (`Credentials`, `UserDetails`, `UserTestData`) with getters/setters for YAML deserialization.

### Key Features

- **Thread-safe**: Driver management supports parallel test execution
- **Configurable**: Browser, headless mode, timeout, and URL configurable via properties file
- **Reusable**: WaitUtil provides common wait operations to reduce code duplication
- **Maintainable**: Page Object Model with centralized page object management

## Troubleshooting

- **Build fails due to Java version mismatch**: Ensure your `JAVA_HOME` and IntelliJ SDK match Java 17 (as specified in `pom.xml`).
- **WebDriver errors (session creation / version mismatch)**: Update your browser driver (ChromeDriver, GeckoDriver, EdgeDriver) to match the installed browser version. Ensure the driver is in your PATH or system PATH.
- **Tests failing intermittently**: 
  - Increase timeout value in `config.properties`
  - Use `WaitUtil` methods for explicit waits in page objects
  - Check for test data issues or flaky locators
- **Element not found errors**: Ensure you're using `WaitUtil` methods or page object's `waitForPageToLoad()` before interacting with elements.
- **Dependency issues**: Run `mvn dependency:tree` and resolve version conflicts in `pom.xml`.
- **Configuration not loading**: Verify `config.properties` is in `src/main/resources/` and all required properties are set.

## CI / Headless runs

For CI pipelines, configure the build agent to have a JDK and a browser driver installed or run tests in headless mode. If the project supports headless mode, set the browser option in `config.properties` or via a system property and ensure the driver supports headless execution.

Example: run in headless mode if supported by your framework (check `BrowserFactory` for a `headless` flag):

```powershell
mvn clean test -Dheadless=true
```

## Contributing

- Create a feature branch off `main` (or the repo's primary branch).
- Run `mvn test` and ensure tests pass locally before opening a pull request.
- Add tests and update the test data for any new functionality.


