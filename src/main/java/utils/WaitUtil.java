package utils;

import driverfactory.DriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.List;

/**
 * Utility class for common wait operations in Selenium.
 * Provides reusable wait methods to reduce code duplication and improve maintainability.
 */
public class WaitUtil {
    
    /**
     * Gets a WebDriverWait instance with configured timeout.
     * @return WebDriverWait instance
     */
    private static WebDriverWait getWait() {
        return new WebDriverWait(DriverFactory.getDriver(), CONSTANTS.getTimeout());
    }

    /**
     * Waits for an element to be visible.
     * @param locator The By locator of the element
     * @return WebElement once it becomes visible
     */
    public static WebElement waitForElementToBeVisible(By locator) {
        return getWait().until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    /**
     * Waits for an element to be clickable.
     * @param locator The By locator of the element
     * @return WebElement once it becomes clickable
     */
    public static WebElement waitForElementToBeClickable(By locator) {
        return getWait().until(ExpectedConditions.elementToBeClickable(locator));
    }

    /**
     * Waits for all elements matching the locator to be visible.
     * @param locator The By locator of the elements
     * @return List of WebElements once all become visible
     */
    public static List<WebElement> waitForAllElementsVisible(By locator) {
        return getWait().until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));
    }

    /**
     * Waits for an element to disappear (not present in DOM or not visible).
     * @param locator The By locator of the element
     * @return true if element disappears within timeout, false otherwise
     */
    public static boolean waitForElementToDisappear(By locator) {
        return getWait().until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }

    /**
     * Waits for an element to be present in DOM (may not be visible).
     * @param locator The By locator of the element
     * @return WebElement once it's present in DOM
     */
    public static WebElement waitForElementToBePresent(By locator) {
        return getWait().until(ExpectedConditions.presenceOfElementLocated(locator));
    }

    /**
     * Waits for text to be present in an element.
     * @param locator The By locator of the element
     * @param text The text to wait for
     * @return true if text is present within timeout
     */
    public static boolean waitForTextToBePresentInElement(By locator, String text) {
        return getWait().until(ExpectedConditions.textToBePresentInElementLocated(locator, text));
    }

    /**
     * Waits for a specific duration (useful for explicit delays).
     * @param seconds Number of seconds to wait
     */
    public static void waitForSeconds(int seconds) {
        try {
            Thread.sleep(seconds * 1000L);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Wait interrupted", e);
        }
    }
}

