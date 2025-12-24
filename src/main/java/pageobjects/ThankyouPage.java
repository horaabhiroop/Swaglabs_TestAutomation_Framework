package pageobjects;

import basepage.AbstractBasePage;
import driverfactory.DriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * ThankyouPage class representing the thank you page and its interactions.
 */
public class ThankyouPage extends AbstractBasePage {
    private final WebDriver driver;

    public ThankyouPage() {
        driver = DriverFactory.getDriver();
    }

    public ThankyouPage(WebDriver driver) {
        this.driver = driver;
    }

    private final static By COMPLETE_HEADER = By.cssSelector(".complete-header"); //Thank you for your order!

    @Override
    public WebElement waitForPageToLoad() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(COMPLETE_HEADER));
    }

    public String getConfirmationMsg() {
        return driver.findElement(COMPLETE_HEADER).getText();
    }
}
