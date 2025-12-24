package basepage;

import driverfactory.DriverFactory;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.CONSTANTS;

/**
 * Abstract base page class that provides common functionality for all page objects.
 */
public abstract class AbstractBasePage {
    protected WebDriverWait wait;

    public AbstractBasePage() {
        wait = new WebDriverWait(DriverFactory.getDriver(), CONSTANTS.getTimeout());
    }

    public abstract WebElement waitForPageToLoad();

}
