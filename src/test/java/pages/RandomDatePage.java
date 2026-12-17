package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import java.util.Arrays;
import java.util.List;

public class RandomDatePage {

    public RandomDatePage(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    @FindBy(id = "count")
    WebElement count;

    @FindBy(id = "format")
    WebElement format;

    @FindBy(id = "custom-format")
    WebElement customFormat;

    @FindBy(id = "start")
    WebElement startDate;

    @FindBy(id = "end")
    WebElement endDate;

    @FindBy(xpath = "//button[contains(.,'Generate Random Date')]")
    WebElement generateButton;

    @FindBy(id = "generatedRandomDateTextArea")
    WebElement output;

    public void setCount(String number) {
        count.clear();
        count.sendKeys(number);
    }

    public void selectFormat(String visibleText) {
        new Select(format).selectByVisibleText(visibleText);
    }

    public void setCustomFormat(String text) {
        customFormat.clear();
        customFormat.sendKeys(text);
    }

    public void setDateRange(String start, String end) {
        startDate.clear();
        startDate.sendKeys(start);
        endDate.clear();
        endDate.sendKeys(end);
    }

    public void setStartDate(String start) {
        startDate.clear();
        startDate.sendKeys(start);
    }

    public void clickGenerate() {
        generateButton.click();
    }

    // Full text of the output box
    public String getOutputText() {
        return output.getAttribute("value");
    }

    // Output split into one date per line
    public List<String> getDates() {
        String text = getOutputText();
        if (text.isEmpty()) {
            return List.of();
        }
        return Arrays.asList(text.split("\n"));
    }
}
