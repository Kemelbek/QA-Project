package tests;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class CountTest extends BaseTest {

    @Test(description = "TC-01 Default values give 10 dates")
    public void defaultCount() {
        Assert.assertEquals(page.getDates().size(), 10);
    }

    @DataProvider(name = "validCounts")
    public Object[][] validCounts() {
        return new Object[][]{
                {"1", 1},
                {"5", 5},
                {"50", 50}
        };
    }

    @Test(dataProvider = "validCounts", description = "TC-02 Number of dates matches the count")
    public void countMatches(String count, int expectedNumberOfDates) {
        page.setCount(count);
        page.clickGenerate();
        Assert.assertEquals(page.getDates().size(), expectedNumberOfDates);
    }
}
