# BUG-001: Custom format shows wrong month names (March, August, September, November, December)

**Severity:** High
**Priority:** High
**Found by:** manual test TC-18/TC-19 and automated test `CustomFormatTest.monthNameIsCorrect`

## Environment
- Page: https://codebeautify.org/generate-random-date
- Browser: Chrome 158

## Steps to reproduce
1. Open the page.
2. Set "How many dates to generate?" to `1`.
3. In "Date Output Format" choose **Custom date format**.
4. In the custom format field type `month DD, YYYY`.
5. Set Start date and End date to `2024-03-15 10:20:30`.
6. Click **Generate Random Date**.

## Expected result
`March 15, 2024`

## Actual result
`Marc10 15, 2024`

The same happens with other months:

| Date | Expected | Actual |
|---|---|---|
| 2024-03-15 10:20:30 | March 15, 2024 | Marc**10** 15, 2024 |
| 2024-08-15 10:20:30 | August 15, 2024 | Augu**30**t 15, 2024 |
| 2024-09-15 10:20:30 | September 15, 2024 | Septe**20**ber 15, 2024 |
| 2024-11-15 10:20:30 | November 15, 2024 | Nove**20**ber 15, 2024 |
| 2024-12-15 10:20:30 | December 15, 2024 | Dece**20**ber 15, 2024 |

The other 7 months are correct.

## Notes
It looks like letters inside the month name are replaced by other tokens:
`h` → hour (10), `s` → seconds (30), `m` → minutes (20).
The month name is inserted first, and then the letters `h`, `m`, `s` inside it are treated as tokens.

## Screenshot
![Bug 1](../screenshots/bug-A-month-name.png)
