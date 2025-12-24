package pageobjects;

import basepage.AbstractBasePage;
import driverfactory.DriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * LoginPage class representing the login page and its interactions.
 */
public class LoginPage extends AbstractBasePage {
    private final WebDriver driver;
    private static final By USERNAME_FIELD = By.id("user-name");
    private static final By PASSWORD_FIELD = By.id("password");
    private static final By LOGIN_BTN = By.id("login-button");
    private static final By LOGIN_FORM = By.id("login_button_container");

    public LoginPage() {
        this.driver = DriverFactory.getDriver();
    }

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }


    @Override
    public WebElement waitForPageToLoad() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(LOGIN_FORM));
    }

    public void setCredentials(String username, String password) {
        wait.until(ExpectedConditions.elementToBeClickable(USERNAME_FIELD)).sendKeys(username);
        driver.findElement(PASSWORD_FIELD).sendKeys(password);
    }

    public void clickLoginBtn() {
        driver.findElement(LOGIN_BTN).click();
    }

    public ProductsPage isLoginSuccessful() {
        ProductsPage productsPage = new ProductsPage();
        boolean displayed = productsPage.waitForPageToLoad().isDisplayed();
        if (displayed) {
            return productsPage;
        }
        return null;
    }


}
