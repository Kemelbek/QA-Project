# Test Cases – Random Date Generator

Page: https://codebeautify.org/generate-random-date

## What I tested
- Number of dates ("How many dates to generate?")
- Start date and End date
- Output formats in the dropdown, including Custom format
- Generate, Copy and Download buttons

Not tested: the rest of the website (menu, login, favorites, ads).

## My assumptions
There is no written requirement, so I expected:
- all dates should be between Start and End
- the number of dates should match the number I enter
- each format should look like its name in the dropdown
- wrong input should show an error message

## Environment
Browser: TODO (for example Chrome 131)
Computer: TODO (for example macOS or Windows 11)

## Test cases

| ID | Test | Steps | Expected | Result |
|---|---|---|---|---|
| TC-01 | Default values | Open the page | 10 dates between 2020 and 2099 | |
| TC-02 | Count = 1 | Enter 1 | 1 date | |
| TC-03 | Count = 0 | Enter 0 | Error message | |
| TC-04 | Negative count | Enter -3 | Error message | |
| TC-05 | Count with decimal | Enter 2.5 | Error message or 2 dates | |
| TC-06 | Start = End | Start and End = 2024-06-01 12:00:00 | All dates are 2024-06-01 12:00:00 | |
| TC-07 | One day range | 2024-06-01 00:00:00 to 2024-06-01 23:59:59 | All dates on June 1, 2024 | |
| TC-08 | Leap day | 2024-02-29 00:00:00 to 2024-02-29 23:59:59 | All dates on Feb 29, 2024 | |
| TC-09 | Date that doesn't exist | Start and End = 2023-02-30 | Error message | |
| TC-10 | Start after End | Start 2030-01-01, End 2020-01-01 | Error message | |
| TC-11 | Wrong text in Start date | Type "abc" in Start date | Error message, old dates cleared | |
| TC-12 | Empty Start date | Delete Start date | Error message | |
| TC-13 | Format MM-DD-YYYY | Start = End = 2024-03-15 10:20:30 | 03-15-2024 | |
| TC-14 | Format YYYY-MM-DD hh:mm:ss | same date | 2024-03-15 10:20:30 | |
| TC-15 | Format Year Month Date | same date | 2024 March 15 10:20:30 | |
| TC-16 | Format Year Date Month | same date | 2024 15 March 10:20:30 | |
| TC-17 | Format Month Date Year | same date | March 15 2024 10:20:30 | |
| TC-18 | Custom format "month DD, YYYY" | same date | March 15, 2024 | |
| TC-19 | Custom format with other months | Try August and December | August 15, 2024 / December 15, 2024 | |
| TC-20 | Custom format "YYYY/YYYY" | same date | 2024/2024 | |
| TC-21 | Generate button | Click Generate twice | New dates each time | |
| TC-22 | Copy button | Click Copy, paste in Notepad | Same text as on the page | |
| TC-23 | Download button | Click Download | File has the same dates | |
