package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class DateRangeTest extends BaseTest {

    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    @Test(description = "TC-06 Start = End gives exactly that date")
    public void startEqualsEnd() {
        page.selectFormat("YYYY-MM-DD hh:mm:ss");
        page.setDateRange("2024-06-01 12:00:00", "2024-06-01 12:00:00");
        page.clickGenerate();
        for (String date : page.getDates()) {
            Assert.assertEquals(date, "2024-06-01 12:00:00");
        }
    }

    @Test(description = "TC-07 All dates are inside a one-day range")
    public void allDatesInsideRange() {
        LocalDateTime start = LocalDateTime.parse("2024-06-01 00:00:00", formatter);
        LocalDateTime end = LocalDateTime.parse("2024-06-01 23:59:59", formatter);

        page.selectFormat("YYYY-MM-DD hh:mm:ss");
        page.setCount("100");
        page.setDateRange("2024-06-01 00:00:00", "2024-06-01 23:59:59");
        page.clickGenerate();

        for (String text : page.getDates()) {
            LocalDateTime date = LocalDateTime.parse(text, formatter);
            Assert.assertFalse(date.isBefore(start), text + " is before the start date");
            Assert.assertFalse(date.isAfter(end), text + " is after the end date");
        }
    }

    @Test(description = "TC-08 Leap day Feb 29, 2024")
    public void leapDay() {
        page.selectFormat("YYYY-MM-DD hh:mm:ss");
        page.setDateRange("2024-02-29 00:00:00", "2024-02-29 23:59:59");
        page.clickGenerate();
        for (String date : page.getDates()) {
            Assert.assertTrue(date.startsWith("2024-02-29"), date + " is not on Feb 29");
        }
    }
}
