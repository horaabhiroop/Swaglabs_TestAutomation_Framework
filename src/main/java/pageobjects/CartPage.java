package pageobjects;

import basepage.AbstractBasePage;
import driverfactory.DriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * CartPage class representing the shopping cart page and its interactions.
 */

public class CartPage extends AbstractBasePage {
    private final WebDriver driver;

    public CartPage() {
        this.driver = DriverFactory.getDriver();
    }

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }


    private final static By YOUR_CART_HEADING = By.className("title");
    private final static By CHECKOUT_BTN = By.id("checkout");
    //    Checkout Form
    private final static By FIRSTNAME = By.id("first-name");
    private final static By LASTNAME = By.id("last-name");
    private final static By ZIPCODE = By.id("postal-code");
    private final static By CONTINUE_BTN = By.id("continue");


    @Override
    public WebElement waitForPageToLoad() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(YOUR_CART_HEADING));
    }

    public void clickCheckout() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(CHECKOUT_BTN)).click();
    }

    public void fillUserDetails(String firstName, String lastName, String zipCode) {
        wait.until(ExpectedConditions.elementToBeClickable(FIRSTNAME)).sendKeys(firstName);
        wait.until(ExpectedConditions.elementToBeClickable(LASTNAME)).sendKeys(lastName);
        wait.until(ExpectedConditions.elementToBeClickable(ZIPCODE)).sendKeys(zipCode);
    }

    public OverviewPage goToOverview() {
        driver.findElement(CONTINUE_BTN).click();
        OverviewPage overviewPage = new OverviewPage();
        boolean displayed = overviewPage.waitForPageToLoad().isDisplayed();
        if (displayed) {
            return overviewPage;
        }
        return null;
    }
}
