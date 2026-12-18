# Test Report – Random Date Generator

**Page:** https://codebeautify.org/generate-random-date
**Date:** December 2026
**Tester:** Kemelbek Irsaliev

## 1. Summary
I tested the random date generator with manual and automated tests.
The basic function works: the default settings give 10 valid dates in the range, and the main
numeric formats are correct. But I found **3 bugs** in output formats and input validation,
plus a few smaller issues. The most serious one is that the Custom format shows wrong month
names for 5 of 12 months.

## 2. Scope
**Tested:** number of dates, start/end date, all output formats, custom format, Generate button.
**Not tested:** the rest of the website (menu, login, favorites, share, ads).

## 3. Approach
1. **Exploratory testing** – I opened the page and tried the fields to understand how it works.
2. **Test cases** – I wrote 23 test cases ([test-cases.md](test-cases.md)) using:
   - equivalence partitioning (valid / invalid / empty input)
   - boundary values (count 0 and 1, start = end, leap day Feb 29, Feb 30)
   - negative testing (text in date field, start after end)
3. **Automation** – Java + Selenium WebDriver + TestNG + Maven with Page Object Model.
   I used DataProviders to check every format and all 12 months.
4. I checked the page's network activity and JavaScript: the generator runs fully in the browser
   and does not call an API, so API testing was not needed.

## 4. Environment
- Chrome 158 (automated run, headless)
- Chrome on macOS (full suite run in IntelliJ with a visible browser)

## 5. Results

### Manual test cases
| Total | Pass | Fail | Not run |
|---|---|---|---|
| 23 | 10 | 11 | 2 |

TC-22 (Copy) and TC-23 (Download) were not run because of time.

### Automated tests (`mvn test` / `testng.xml`)
| Test class | Tests | Pass | Fail |
|---|---|---|---|
| CountTest | 4 | 4 | 0 |
| DateRangeTest | 3 | 3 | 0 |
| FormatTest | 7 | 6 | 1 (Bug 2) |
| CustomFormatTest | 13 | 7 | 6 (Bug 1 ×5, repeated token) |
| InvalidInputTest | 1 | 0 | 1 (Bug 3) |
| **Total** | **28** | **20** | **8** |

All 8 automated failures are real defects in the generator, not problems in the tests.
For every failed test the framework saved a screenshot automatically in [`screenshots/auto/`](../screenshots/auto/).

## 6. Bugs found

| ID | Title | Severity |
|---|---|---|
| [BUG-001](../bug-reports/BUG-001-custom-format-month-name.md) | Custom format shows wrong month names (e.g. "Marc10") | High |
| [BUG-002](../bug-reports/BUG-002-year-date-month-format.md) | "Year Date Month" gives the same output as "Year Month Date" | Medium |
| [BUG-003](../bug-reports/BUG-003-invalid-date-no-error.md) | Invalid/empty date shows no error and keeps old dates | Medium |

### Smaller issues / improvement ideas
- Same token twice in Custom format (`YYYY/YYYY`) gives `2024/24YY`.
- Count 0, negative or text gives an empty result with no message.
- Count 2.5 gives 3 dates and an extra empty line.
- Invalid date `2023-02-30` silently becomes March 2.
- Start date after End date is accepted with no warning.
- Date without time (`2024-06-01`) is read as UTC, so in US time zones the result shows the day before.
- No maximum for count; very large numbers can slow down the page.

## 7. Conclusion
The generator works for simple use with the default formats, but the **Custom format and the
"Year Date Month" option give wrong results**, and **invalid input is not validated**.
I recommend fixing BUG-001 first, then adding input validation with clear error messages.
