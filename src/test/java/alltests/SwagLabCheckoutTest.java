package alltests;

import basetest.TestBase;
import org.testng.Assert;
import org.testng.annotations.Test;
import pageobjects.*;
import utils.CONSTANTS;
import utils.ReportUtil;

/**
 * SwagLabCheckoutTest class contains test methods to perform a complete checkout process on the Swag Labs application.
 */
public class SwagLabCheckoutTest extends TestBase {
    private double actualTotal = 0;

    @Test
    public void loginTest() {
        LoginPage loginPage = pageManager.getLoginPage();
        loginPage.waitForPageToLoad();
        String username = testData.getCredentials().getUsername();
        String password = testData.getCredentials().getPassword();
        loginPage.setCredentials(username, password);
        loginPage.clickLoginBtn();
        productsPage = loginPage.isLoginSuccessful();
        Assert.assertNotNull(productsPage);
    }

    @Test(dependsOnMethods = {"loginTest"})
    public void addRandomProductTest() {
        productsPage.addRandomItem(3);
        actualTotal = productsPage.getTotalOfAddedProductsWithTax();
        cartPage = productsPage.goToCart();
        Assert.assertNotNull(cartPage);
    }

    @Test(dependsOnMethods = {"addRandomProductTest"})
    public void checkoutTest() {
        cartPage.clickCheckout();
        String firstname = testData.getUser_details().getFirstname();
        String lastname = testData.getUser_details().getLastname();
        String zipcode = testData.getUser_details().getZipcode();
        cartPage.fillUserDetails(firstname, lastname, zipcode);
        overviewPage = cartPage.goToOverview();
        Assert.assertNotNull(overviewPage);
    }

    @Test(dependsOnMethods = {"checkoutTest"})
    public void assertTotal() {
        double total = overviewPage.getTotal();
        ReportUtil.logMessage("Total: " + total);
        Assert.assertEquals(actualTotal, total);
        thankyouPage = overviewPage.clickFinish();
        Assert.assertNotNull(thankyouPage);
    }

    @Test(dependsOnMethods = {"assertTotal"})
    public void orderSuccessTest() {
        String confirmationMsg = thankyouPage.getConfirmationMsg();
//        Assert.fail("Failing this method to check failure screenshot");
        Assert.assertEquals(confirmationMsg, CONSTANTS.CONFIRMATION_MESSAGE, "Failed to place order.");
    }


}
