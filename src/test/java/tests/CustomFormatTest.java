package tests;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class CustomFormatTest extends BaseTest {

    @DataProvider(name = "months")
    public Object[][] months() {
        return new Object[][]{
                {"2024-01-15 10:20:30", "January"},
                {"2024-02-15 10:20:30", "February"},
                {"2024-03-15 10:20:30", "March"},
                {"2024-04-15 10:20:30", "April"},
                {"2024-05-15 10:20:30", "May"},
                {"2024-06-15 10:20:30", "June"},
                {"2024-07-15 10:20:30", "July"},
                {"2024-08-15 10:20:30", "August"},
                {"2024-09-15 10:20:30", "September"},
                {"2024-10-15 10:20:30", "October"},
                {"2024-11-15 10:20:30", "November"},
                {"2024-12-15 10:20:30", "December"}
        };
    }

    // Bug A: March, August and December are expected to FAIL
    @Test(dataProvider = "months", description = "TC-18/19 Custom format shows the full month name")
    public void monthNameIsCorrect(String date, String monthName) {
        page.setCount("1");
        page.setDateRange(date, date);
        page.selectFormat("Custom date format");
        page.setCustomFormat("month DD, YYYY");
        page.clickGenerate();
        Assert.assertEquals(page.getOutputText(), monthName + " 15, 2024");
    }

    // Bug D: expected to FAIL (actual is "2024/24YY")
    @Test(description = "TC-20 Same token used twice")
    public void repeatedToken() {
        String date = "2024-03-15 10:20:30";
        page.setCount("1");
        page.setDateRange(date, date);
        page.selectFormat("Custom date format");
        page.setCustomFormat("YYYY/YYYY");
        page.clickGenerate();
        Assert.assertEquals(page.getOutputText(), "2024/2024");
    }
}
