# BUG-003: Invalid or empty Start/End date shows no error and keeps the old dates

**Severity:** Medium
**Priority:** High (user can think the old dates are the new result)
**Found by:** manual tests TC-11/TC-12 and automated test `InvalidInputTest.invalidStartDate`

## Environment
- Page: https://codebeautify.org/generate-random-date
- Browser: Chrome 158

## Steps to reproduce
1. Open the page and click **Generate Random Date** (10 dates are shown).
2. In **Start date** type `abc` (or delete the text).
3. Click **Generate Random Date**.

## Expected result
An error message like "Start date is not valid", and the old dates are cleared.

## Actual result
- No error message.
- The output does not change – the old dates stay on the screen as if they were generated for the new input.
- The browser console shows a JavaScript error:
  `Cannot read properties of undefined (reading 'showWarningBadge')`

The same happens with an invalid or empty **End date**.

## Screenshot
![Bug 3](../screenshots/bug-C-invalid-start-date.png)
