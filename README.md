# QA-Project – Random Date Generator testing

Technical challenge for the QA/Test Engineer role at Digital Aid Seattle.

Tested page: https://codebeautify.org/generate-random-date (only the date generator).

## Answers

1. Technology stacks I work with:

2. Years of testing experience:

3. Testing challenge:
   - Test cases: [docs/test-cases.md](docs/test-cases.md)
   - Test report: docs/test-report.md (coming)
   - Bug reports: [bug-reports/](bug-reports/) (coming)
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
