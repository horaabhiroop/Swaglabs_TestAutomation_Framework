package basetest;

import datamodel.UserTestData;
import driverfactory.BrowserFactory;
import driverfactory.DriverFactory;
import managers.PageObjectManager;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;
import pageobjects.CartPage;
import pageobjects.OverviewPage;
import pageobjects.ProductsPage;
import pageobjects.ThankyouPage;
import utils.ConfigLoader;
import utils.PropReader;

/**
 * TestBase class to set up and tear down the test environment.
 * It initializes the WebDriver, Page Object Manager, and loads test data.
 */
public abstract class TestBase {
    protected PageObjectManager pageManager;
    protected ProductsPage productsPage;
    protected CartPage cartPage;
    protected OverviewPage overviewPage;
    protected ThankyouPage thankyouPage;
    protected UserTestData testData;

    @BeforeSuite
    public void setup() {
        DriverFactory.setDriver(BrowserFactory.createBrowser());
        DriverFactory.getDriver().get(PropReader.getProperty("appUrl"));
    }

    @BeforeClass
    public void loadConfig() {
        pageManager = new PageObjectManager();
        testData = ConfigLoader.loadTestData();
    }


    @AfterSuite
    public void tearDown() {
        DriverFactory.removeDriver();
    }


}
