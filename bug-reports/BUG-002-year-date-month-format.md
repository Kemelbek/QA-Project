# BUG-002: "Year Date Month hh:mm:ss" gives the same output as "Year Month Date hh:mm:ss"

**Severity:** Medium
**Priority:** Medium
**Found by:** manual test TC-16 and automated test `FormatTest.formatOutput`

## Environment
- Page: https://codebeautify.org/generate-random-date
- Browser: Chrome 158

## Steps to reproduce
1. Open the page.
2. Set "How many dates to generate?" to `1`.
3. Set Start date and End date to `2024-03-15 10:20:30`.
4. Choose **Year Month Date hh:mm:ss** → output is `2024 March 15 10:20:30` (correct).
5. Choose **Year Date Month hh:mm:ss**.

## Expected result
`2024 15 March 10:20:30` (year, then date, then month, like the option name says)

## Actual result
`2024 March 15 10:20:30` – exactly the same as "Year Month Date". The date and month are not swapped.

## Screenshots
Year Month Date:
![Year Month Date](../screenshots/bug-B-year-month-date.png)

Year Date Month (same result):
![Year Date Month](../screenshots/bug-B-year-date-month.png)
