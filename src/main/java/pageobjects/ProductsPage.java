package pageobjects;

import basepage.AbstractBasePage;
import driverfactory.DriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import utils.ReportUtil;

import java.util.Collections;
import java.util.List;

/**
 * ProductsPage class representing the products page and its interactions.
 */
public class ProductsPage extends AbstractBasePage {

    private final WebDriver driver;

    public ProductsPage() {
        this.driver = DriverFactory.getDriver();
    }

    public ProductsPage(WebDriver driver) {
        this.driver = driver;
    }

    double total = 0;

    private final static By INVENTORY_CONTAINER = By.id("inventory_container");
    private final static By INVENTORY_ITEMS = By.className("inventory_item");
    private final static By CART_ICON = By.className("shopping_cart_link");

    @Override
    public WebElement waitForPageToLoad() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(INVENTORY_CONTAINER));
    }

    public void addRandomItem(int n) {
        List<WebElement> items = driver.findElements(INVENTORY_ITEMS);
        Collections.shuffle(items);

        for (int i = 0; i < n; i++) {
            WebElement item = items.get(i);
            String itemName = item.findElement(By.className("inventory_item_name")).getText();
            String itemPrice = item.findElement(By.className("inventory_item_price")).getText();
            double price = Double.parseDouble(itemPrice.replace("$", ""));
            item.findElement(By.tagName("button")).click();
            total += price;
            ReportUtil.logMessage("Selected Item " + (i + 1) + ": " + itemName + " has price: " + itemPrice);
        }
    }

    public Double getTotalOfAddedProductsWithTax() {
        return total;
    }

    public CartPage goToCart() {
        driver.findElement(CART_ICON).click();
        CartPage cartPage = new CartPage();
        boolean displayed = cartPage.waitForPageToLoad().isDisplayed();
        if (displayed) {
            return cartPage;
        }
        return null;
    }

}
