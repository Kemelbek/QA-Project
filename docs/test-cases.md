# Test Plan & Test Cases – Random Date Generator

## 1. Objective

Check that the Random Date Generator produces the requested number of valid random dates,
inside the requested range, in the selected output format, and that it handles invalid input
in a clear and safe way.

## 2. Scope

**In scope**
- "How many dates to generate?" (count)
- "Date Output Format" dropdown (9 options), including **Custom date format**
- Start date / End date fields
- Generate button and live regeneration while typing
- Output text area, Copy button, Download button
- Basic usability, cross-browser behavior

**Out of scope**
- Site header/navigation, Login, Add to Fav, Save & Share, "New" button, ads, social share
- Performance/load testing of the server (the generator runs in the browser)
- Statistical proof of randomness (only basic distribution checks are done)

## 3. Assumptions

There is no written specification, so expected results are based on the page's own labels
and on common sense for a date tool:

1. Every generated date must be **between Start and End (inclusive)**.
2. The output must contain **exactly `count`** dates, one per line.
3. Each format option must produce the order its **label** describes
   (for example "Year Date Month" → `2024 15 March …`).
4. Custom format tokens are those listed on the page:
   `YYYY YY MM month mon DD d hh h mm m ss s`. Any other text stays unchanged.
5. Invalid input (bad date, start after end, count ≤ 0, non-numeric count) should show a
   **clear message** and must not leave old results that look like new ones.
6. Dates are entered and shown in the user's **local time zone** unless the format says otherwise (ISO 8601 = UTC "Z").

## 4. Test environment

| Item | Value |
|---|---|
| Browsers | Chrome (latest), Firefox (latest), Edge (latest) |
| OS | macOS / Windows (manual), Linux headless Chrome (automation) |
| Screen sizes | Desktop 1920×1080, mobile 390×844 |
| Test data | Ranges chosen per test case below |

## 5. Approach and techniques

| Technique | Where it is used |
|---|---|
| **Exploratory testing** | First session to learn the page and find risky areas |
| **Equivalence partitioning** | Valid / invalid / empty values for count, dates, formats |
| **Boundary value analysis** | count = 0, 1, large; start = end; leap day; Feb 30; year edges |
| **Negative testing** | Text in number fields, invalid dates, start after end |
| **Decision table** | Each format option × expected token order |
| **Grey-box review** | Reading the page's JavaScript to locate risky logic, then confirming by black-box tests |
| **Automation (Selenium + TestNG)** | Repeatable checks that need many samples (range, count, format patterns) |

**Priority:** P1 = core function / data correctness, P2 = important but has a workaround, P3 = cosmetic / minor.

## 6. Test cases

Legend: **Type** M = manual, A = automated. **Status** is filled in during execution (see the test report).

### 6.1 Count – "How many dates to generate?"

| ID | Title | Steps / Input | Expected result | Priority | Technique | Type | Status |
|---|---|---|---|---|---|---|---|
| TC-01 | Default count | Open page | 10 dates shown, one per line | P1 | Smoke | A | |
| TC-02 | Count = 1 | count = 1 | Exactly 1 date, no empty line | P1 | BVA | A | |
| TC-03 | Count = 50 | count = 50 | Exactly 50 dates | P2 | EP | A | |
| TC-04 | Count = 0 | count = 0 | No dates **and** a message such as "Enter a number ≥ 1" | P2 | BVA / Negative | A | |
| TC-05 | Negative count | count = -3 | Same as TC-04 | P2 | Negative | A | |
| TC-06 | Decimal count | count = 2.5 | Rejected or rounded, with no empty lines | P3 | Negative | A | |
| TC-07 | Non-numeric count | type "abc" | Input is rejected; a clear message is shown | P3 | Negative | M | |
| TC-08 | Very large count | count = 200000 | Page stays responsive, or there is a documented maximum | P2 | BVA / Robustness | M | |

### 6.2 Date range – Start date / End date

| ID | Title | Steps / Input | Expected result | Priority | Technique | Type | Status |
|---|---|---|---|---|---|---|---|
| TC-09 | Default range | 2020-01-01 00:00:00 → 2099-12-31 23:59:59, count 100 | All dates inside range | P1 | Smoke | A | |
| TC-10 | Narrow range (1 day) | 2024-06-01 00:00:00 → 2024-06-01 23:59:59, count 50 | All dates on 2024-06-01 | P1 | EP | A | |
| TC-11 | Start = End | 2024-06-01 12:00:00 both | Every date = 2024-06-01 12:00:00 | P1 | BVA | A | |
| TC-12 | Leap day | 2024-02-29 00:00:00 → 2024-02-29 23:59:59 | All dates on Feb 29 2024 | P2 | BVA | A | |
| TC-13 | Invalid calendar date | Start/End = 2023-02-30 | Error message; no silent roll-over to March | P2 | Negative | A | |
| TC-14 | Start after End | Start 2030-01-01, End 2020-01-01 | Error message, or the range is swapped with a notice | P2 | Negative | A | |
| TC-15 | Invalid start text | Start = "abc" | Clear error message; output does not show old dates | P1 | Negative | A | |
| TC-16 | Invalid end text | End = "abc" | Same as TC-15 | P1 | Negative | A | |
| TC-17 | Empty start | Start = "" | Same as TC-15 | P1 | Negative | A | |
| TC-18 | Date-only input | Start = End = 2024-06-01 | Dates on 2024-06-01 in local time (not the previous day) | P2 | EP | A | |
| TC-19 | Other input style | Start = End = 01/02/2024 | Accepted consistently in all browsers | P3 | Cross-browser | M | |
| TC-20 | Distribution | Default range, count 1000 | Dates spread across the range (e.g. every decade appears); few duplicates | P3 | Statistical sanity | A | |

### 6.3 Output formats (dropdown)

Fixed input for every row: Start = End = **2024-03-15 10:20:30**, count = 1.

| ID | Format option | Expected output | Priority | Type | Status |
|---|---|---|---|---|---|
| TC-21 | MM-DD-YYYY | `03-15-2024` | P1 | A | |
| TC-22 | YYYY-MM-DD hh:mm:ss | `2024-03-15 10:20:30` | P1 | A | |
| TC-23 | YYYY-DD-MM hh:mm:ss | `2024-15-03 10:20:30` | P2 | A | |
| TC-24 | MM-DD-YYYY hh:mm:ss | `03-15-2024 10:20:30` | P2 | A | |
| TC-25 | ISO 8601 | Valid ISO 8601 string, e.g. `2024-03-15T17:20:30Z` in a UTC-7 browser (time converted to UTC) | P2 | A | |
| TC-26 | Year Month Date hh:mm:ss | `2024 March 15 10:20:30` | P2 | A | |
| TC-27 | Year Date Month hh:mm:ss | `2024 15 March 10:20:30` | P2 | A | |
| TC-28 | Month Date Year hh:mm:ss | `March 15 2024 10:20:30` | P2 | A | |

### 6.4 Custom date format

Fixed input: Start = End = the date in the row, count = 1, format = **Custom**.

| ID | Title | Date | Custom format | Expected output | Priority | Type | Status |
|---|---|---|---|---|---|---|---|
| TC-29 | All numeric tokens | 2024-03-05 08:07:09 | `YYYY-MM-DD hh:mm:ss` | `2024-03-05 08:07:09` | P1 | A | |
| TC-30 | Short tokens | 2024-03-05 08:07:09 | `YY d h m s` | `24 5 8 7 9` | P2 | A | |
| TC-31 | Full month name – March | 2024-03-15 10:20:30 | `month DD, YYYY` | `March 15, 2024` | P1 | A | |
| TC-32 | Full month name – all 12 months | 15th of each month 2024, 10:20:30 | `month` | Exact month name (January … December) | P1 | A | |
| TC-33 | Short month name | 2024-03-15 10:20:30 | `DD mon YYYY` | `15 Mar 2024` | P2 | A | |
| TC-34 | Repeated token | 2024-03-15 10:20:30 | `YYYY/YYYY` | `2024/2024` | P3 | A | |
| TC-35 | Literal text kept | 2024-03-15 10:20:30 | `Date: YYYY` | `Date: 2024` (letters "D","a","t","e" not replaced) | P3 | M | |
| TC-36 | Empty custom format | any | *(empty)* | Message, or a sensible default format | P3 | M | |

### 6.5 Buttons, output and UI

| ID | Title | Steps | Expected result | Priority | Type | Status |
|---|---|---|---|---|---|---|
| TC-37 | Generate gives new values | Click Generate twice | Output changes (new random dates) | P1 | A | |
| TC-38 | Live regeneration | Change any field | Output updates without clicking Generate | P3 | M | |
| TC-39 | Copy button | Click Copy, paste into a text editor | Pasted text equals the output exactly | P2 | M | |
| TC-40 | Download button | Click Download | A text file downloads with exactly the output lines | P2 | M | |
| TC-41 | Labels and help text | Read all labels | Clear, correct spelling, tokens explained | P3 | M | |
| TC-42 | Keyboard use | Tab through fields, Enter on button | All controls reachable and usable | P3 | M | |
| TC-43 | Mobile layout | 390×844 viewport | Controls usable, no overlap | P3 | M | |
| TC-44 | Cross-browser | Run TC-01, TC-21–28, TC-31 in Chrome, Firefox, Edge | Same results in all browsers | P2 | M | |

## 7. Entry and exit criteria

- **Entry:** the page loads and the generator produces output with default values.
- **Exit:** all P1 and P2 cases executed; every failure has a bug report or is listed as a known issue in the test report.
