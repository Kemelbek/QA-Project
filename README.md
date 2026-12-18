# QA-Project – Random Date Generator testing

Technical challenge for the QA/Test Engineer role at Digital Aid Seattle.

Tested page: https://codebeautify.org/generate-random-date (only the date generator).

## Answers

1. Technology stacks I work with:
   - Languages: Java
   - UI automation: Selenium WebDriver, Page Object Model (PageFactory)
   - Test frameworks: TestNG (assertions, DataProvider, suites), JUnit
   - BDD: Cucumber (Gherkin feature files, step definitions, hooks, Scenario Outline)
   - API testing: Rest Assured, Postman, JSON (Jackson, POJOs, Lombok)
   - Build and tools: Maven, IntelliJ IDEA, Git/GitHub
   - Manual testing: test cases, bug reports, exploratory, regression and smoke testing

2. Years of testing experience:
   About 1 year: QA automation training at Techtorial (Java, Selenium, Cucumber, API testing),
   followed by self-practice projects like this one.

3. Testing challenge:
   - Test cases: [docs/test-cases.md](docs/test-cases.md)
   - Test report: [docs/test-report.md](docs/test-report.md)
   - Bug reports:
     - [BUG-001 Custom format shows wrong month names](bug-reports/BUG-001-custom-format-month-name.md)
     - [BUG-002 "Year Date Month" format gives the same output as "Year Month Date"](bug-reports/BUG-002-year-date-month-format.md)
     - [BUG-003 Invalid date shows no error and keeps old dates](bug-reports/BUG-003-invalid-date-no-error.md)
   - Automated tests: see below
   - Screenshots: [screenshots/](screenshots/)

## Tools
I used Claude (AI assistant) to help me organize the work and the repository.

## Automated tests

Java 21 + Selenium WebDriver + TestNG + Maven, Page Object Model.

```
src/test/java/
  pages/RandomDatePage.java   locators and actions for the page
  tests/BaseTest.java         opens and closes the browser
  tests/*Test.java            the tests
  utils/                      ConfigReader, DriverHelper
configuration.properties      url, browser, headless
testng.xml                    the suite with all test classes
```

How to run: in IntelliJ right-click `testng.xml` → Run, or in a terminal `mvn test`.

Some tests fail on purpose: they find the bugs in the generator (see bug-reports).

When a test fails, `BaseTest` saves a screenshot automatically to `screenshots/auto/`
(file name = test name + its data). The screenshots there are from the last run.
