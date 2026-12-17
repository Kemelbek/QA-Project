package tests;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import pages.RandomDatePage;
import utils.ConfigReader;
import utils.DriverHelper;

public class BaseTest {

    public WebDriver driver;
    public RandomDatePage page;

    @BeforeMethod
    public void setup() {
        driver = DriverHelper.getDriver();
        driver.get(ConfigReader.readProperty("url"));
        page = new RandomDatePage(driver);
    }

    @AfterMethod
    public void tearDown() {
        DriverHelper.quitDriver();
    }
}
