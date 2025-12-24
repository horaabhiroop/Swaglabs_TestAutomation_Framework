package managers;

import pageobjects.*;

/**
 * Page Object Manager to manage and provide instances of all page objects.
 * Uses lazy initialization pattern for efficient memory usage.
 */
public class PageObjectManager {
    private LoginPage loginPage;
    private ProductsPage productsPage;
    private CartPage cartPage;
    private OverviewPage overviewPage;
    private ThankyouPage thankyouPage;

    public LoginPage getLoginPage() {
        return (loginPage == null) ? loginPage = new LoginPage() : loginPage;
    }

    public ProductsPage getProductsPage() {
        return (productsPage == null) ? productsPage = new ProductsPage() : productsPage;
    }

    public CartPage getCartPage() {
        return (cartPage == null) ? cartPage = new CartPage() : cartPage;
    }

    public OverviewPage getOverviewPage() {
        return (overviewPage == null) ? overviewPage = new OverviewPage() : overviewPage;
    }

    public ThankyouPage getThankyouPage() {
        return (thankyouPage == null) ? thankyouPage = new ThankyouPage() : thankyouPage;
    }
}
