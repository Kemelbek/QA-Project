package tests;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class FormatTest extends BaseTest {

    // Same date for every format, so the expected text is known
    String date = "2024-03-15 10:20:30";

    @DataProvider(name = "formats")
    public Object[][] formats() {
        return new Object[][]{
                {"MM-DD-YYYY", "03-15-2024"},
                {"YYYY-MM-DD hh:mm:ss", "2024-03-15 10:20:30"},
                {"YYYY-DD-MM hh:mm:ss", "2024-15-03 10:20:30"},
                {"MM-DD-YYYY hh:mm:ss", "03-15-2024 10:20:30"},
                {"Year Month Date hh:mm:ss", "2024 March 15 10:20:30"},
                {"Month Date Year hh:mm:ss", "March 15 2024 10:20:30"},
                {"Year Date Month hh:mm:ss", "2024 15 March 10:20:30"}  // Bug B: expected to FAIL
        };
    }

    @Test(dataProvider = "formats", description = "TC-13 to TC-17 Each format looks like its name")
    public void formatOutput(String formatName, String expected) {
        page.setCount("1");
        page.setDateRange(date, date);
        page.selectFormat(formatName);
        page.clickGenerate();
        Assert.assertEquals(page.getOutputText(), expected);
    }
}
