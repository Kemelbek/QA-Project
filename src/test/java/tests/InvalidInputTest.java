package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

public class InvalidInputTest extends BaseTest {

    // Bug C: expected to FAIL - the old dates stay on the screen
    @Test(description = "TC-11 Invalid start date should not keep the old dates")
    public void invalidStartDate() {
        page.clickGenerate();
        String oldDates = page.getOutputText();

        page.setStartDate("abc");
        page.clickGenerate();

        Assert.assertNotEquals(page.getOutputText(), oldDates,
                "Old dates are still shown after entering an invalid start date");
    }
}
