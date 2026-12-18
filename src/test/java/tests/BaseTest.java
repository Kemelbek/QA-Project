package tests;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import pages.RandomDatePage;
import utils.ConfigReader;
import utils.DriverHelper;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Arrays;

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
    public void tearDown(ITestResult result) {
        // If the test failed, save a screenshot as evidence
        if (!result.isSuccess()) {
            takeScreenshot(result);
        }
        DriverHelper.quitDriver();
    }

    private void takeScreenshot(ITestResult result) {
        // File name = test method + its DataProvider values, e.g. monthNameIsCorrect_2024-03-15_10-20-30_March.png
        String name = result.getMethod().getMethodName();
        if (result.getParameters().length > 0) {
            name = name + "_" + Arrays.toString(result.getParameters());
        }
        name = name.replaceAll("[^A-Za-z0-9_-]+", "_").replaceAll("_+$", "");

        File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        try {
            Path folder = Path.of("screenshots", "auto");
            Files.createDirectories(folder);
            Files.copy(screenshot.toPath(), folder.resolve(name + ".png"), StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
