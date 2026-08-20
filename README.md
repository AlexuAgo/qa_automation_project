# QA Automation Project

A small Selenium test automation project built with **Java, JUnit 5 and Maven**.

I built this project to get some hands-on experience with test automation and to learn how a simple UI test framework is structured. The tests use the login flow on [The Internet](https://the-internet.herokuapp.com/login), a website commonly used for Selenium practice.

## What it does

The project currently tests:

- Successful login
- Invalid login credentials
- Logout after a successful login
- Several invalid login cases using a JUnit parameterized test

When a test fails, the framework also saves a screenshot of the browser state.

## Tech Stack

- Java 17
- Selenium WebDriver 4.35.0
- JUnit 5.12.2
- Maven
- Google Chrome
- IntelliJ IDEA

## How it is structured

### Page Object Model

The Selenium locators and browser actions are kept in page classes instead of putting everything directly into the tests.

`LoginPage` handles the login form and login errors, while `SecurePage` handles the authenticated page and logout.

This means the tests can focus on what they are checking rather than on the details of finding every element on the page.

### Base Test

`BaseTest` handles the common browser setup and cleanup.

For every test it:

1. Starts Chrome
2. Opens the login page
3. Creates the `LoginPage`
4. Closes the browser when the test finishes

### Explicit Waits

The page objects use Selenium's `WebDriverWait` instead of fixed `Thread.sleep()` calls. The current timeout is 10 seconds.

### Screenshots on Failure

`ScreenshotOnFailure` is a JUnit 5 `TestWatcher`. When a test fails, it takes a screenshot before the browser is closed.

Screenshots are saved under:

```text
test-results/screenshots/
```

This folder is generated locally and is ignored by Git.

## Tests

### Successful login

Uses the test account provided by the practice website:

```text
tomsmith
SuperSecretPassword!
```

The test checks that the user is redirected to `/secure`.

### Invalid login

Uses invalid credentials and checks that the expected username error is shown.

### Successful logout

Logs in, checks that the logout button is available, logs out, and checks that the user is returned to `/login`.

### Parameterized invalid login

The same test is run with three different combinations of credentials:

| Username | Password | Expected result |
|---|---|---|
| `wronguser` | `wrongpassword` | `Your username is invalid` |
| `tomsmith` | `wrongpassword` | `Your password is invalid` |
| `wronguser` | `SuperSecretPassword!` | `Your username is invalid` |

That gives the project **4 test methods and 6 test executions** in total.

## Running the tests

### Requirements

You need:

- Java 17 JDK
- Maven
- Google Chrome

Check your Java installation with:

```powershell
java -version
javac -version
```

Check Maven with:

```powershell
mvn -version
```

### Run the tests

From the project directory:

```powershell
mvn clean test
```

### Generate the HTML test report

After running the tests:

```powershell
mvn surefire-report:report
```

The report is generated at:

```text
target/reports/surefire.html
```

Maven also writes the raw Surefire results to:

```text
target/surefire-reports/
```

## A simple example of the test flow

```text
JUnit starts the test
        ↓
BaseTest starts Chrome
        ↓
LoginPage performs the login
        ↓
The test checks the expected result
        ↓
The test passes or fails
        ↓
If it fails, a screenshot is saved
        ↓
Chrome is closed
```

## What's next

The project is intentionally still small. The next improvements I would like to add are things such as running the tests automatically through GitHub Actions, expanding the test coverage, and making the reports more useful.
