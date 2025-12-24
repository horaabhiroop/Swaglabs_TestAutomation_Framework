package driverfactory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import utils.CONSTANTS;
import utils.PropReader;

import java.util.HashMap;
import java.util.Map;


/**
 * BrowserFactory class to create WebDriver instances based on configuration.
 */

public class BrowserFactory {

    public static WebDriver createBrowser() {
        String browserName = PropReader.getProperty("browser").toLowerCase();
        String isHeadless = PropReader.getProperty("isHeadless").toLowerCase();
        WebDriver driver;
        switch (browserName) {
            case "firefox" -> driver = new FirefoxDriver();
            case "edge" -> driver = new EdgeDriver(getEdgeOptions(Boolean.parseBoolean(isHeadless)));
            default -> driver = new ChromeDriver(getChromeOptions(Boolean.parseBoolean(isHeadless)));
        }
        driver.manage().timeouts().pageLoadTimeout(CONSTANTS.getTimeout());
        return driver;
    }


    private static ChromeOptions getChromeOptions(boolean isHeadless) {
        ChromeOptions options = new ChromeOptions();
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("profile.password_manager_leak_detection", false);
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        options.setExperimentalOption("prefs", prefs);
        if (isHeadless) {
            options.addArguments("--headless=new");
        }
        options.addArguments("--start-maximized");
        return options;
    }
    private static EdgeOptions getEdgeOptions(boolean isHeadless) {
        EdgeOptions options = new EdgeOptions();
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("profile.password_manager_leak_detection", false);
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        options.setExperimentalOption("prefs", prefs);

        if (isHeadless) {
            options.addArguments("--headless=new");
        }
        options.addArguments("--start-maximized");
        return options;
    }

}
