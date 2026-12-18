package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.time.Duration;

public class DriverHelper {

    // Singleton: only one driver at a time
    private static WebDriver driver;

    private DriverHelper() {}

    public static WebDriver getDriver() {
        if (driver == null) {
            switch (ConfigReader.readProperty("browser")) {
                case "firefox":
                    driver = new FirefoxDriver();
                    break;
                default:
                    ChromeOptions options = new ChromeOptions();
                    // headless=true runs Chrome without a window (useful for servers / CI)
                    if (Boolean.parseBoolean(ConfigReader.readProperty("headless"))) {
                        options.addArguments("--headless=new", "--window-size=1400,1000");
                    }
                    driver = new ChromeDriver(options);
            }
            // in headless mode the size comes from --window-size, so only maximize a real window
            if (!Boolean.parseBoolean(ConfigReader.readProperty("headless"))) {
                driver.manage().window().maximize();
            }
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        }
        return driver;
    }

    public static void quitDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}
