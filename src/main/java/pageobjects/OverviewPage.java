package pageobjects;

import basepage.AbstractBasePage;
import driverfactory.DriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;


/**
 * OverviewPage class representing the overview page and its interactions.
 */
public class OverviewPage extends AbstractBasePage {
    private final WebDriver driver;

    public OverviewPage() {
        driver = DriverFactory.getDriver();
    }

    public OverviewPage(WebDriver driver) {
        this.driver = driver;
    }

    private final By TOTAL_TEXT = By.className("summary_subtotal_label");
    private final By FINISH_BTN = By.id("finish");

    @Override
    public WebElement waitForPageToLoad() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(TOTAL_TEXT));
    }

    public double getTotal() {
        String totalText = driver.findElement(TOTAL_TEXT).getText();
        String number = totalText.split(":")[1].trim().replace("$", "");
        return Double.parseDouble(number);
    }

    public ThankyouPage clickFinish() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(FINISH_BTN)).click();
        ThankyouPage thankyouPage = new ThankyouPage();
        boolean displayed = thankyouPage.waitForPageToLoad().isDisplayed();
        if (displayed) {
            return thankyouPage;
        }
        return null;
    }

}
