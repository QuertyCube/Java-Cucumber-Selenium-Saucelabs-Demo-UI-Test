package stepDefinitions;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.*;
import utils.DriverFactory;

import java.net.MalformedURLException;

/**
 * Step definitions for buying a product scenario.
 * Handles navigation and actions for the Cucumber feature steps.
 */
public class BuyProductSteps {
    // --- Page objects ---
    private HomePage productsPage;
    private ProductDetailPage productDetailPage;
    private CartPage cartPage;
    private LoginPage loginPage;
    private CheckoutPage checkoutPage;
    private ReviewOrderPage reviewOrderPage;
    private PlaceOrderPage placeOrderPage;
    private CompletePage completePage;

    /**
     * Initialize driver and page objects before each scenario.
     */
    @Before
    public void setUp() throws MalformedURLException {
        DriverFactory.initializeDriver();
        productsPage = new HomePage(DriverFactory.getDriver());
        productDetailPage = new ProductDetailPage(DriverFactory.getDriver());
        cartPage = new CartPage(DriverFactory.getDriver());
        loginPage = new LoginPage(DriverFactory.getDriver());
        checkoutPage = new CheckoutPage(DriverFactory.getDriver());
        reviewOrderPage = new ReviewOrderPage(DriverFactory.getDriver());
        placeOrderPage = new PlaceOrderPage(DriverFactory.getDriver());
        completePage = new CompletePage(DriverFactory.getDriver());
    }

    /**
     * Quit driver after each scenario.
     */
    @After
    public void tearDown() {
        DriverFactory.quitDriver();
    }

    // --- Step definitions ---

    @Given("user launches the app")
    public void userLaunchesTheApp() {
        // App launch handled by @Before
    }

    @When("user selects {string}")
    public void userSelectsProduct(String productName) {
        productsPage.selectProduct(productName);
    }

    @When("user selects color {string}")
    public void userSelectsColor(String color) {
        productDetailPage.selectColor(color);
    }

    @When("user sets quantity to {int}")
    public void userSetsQuantity(Integer qty) {
        productDetailPage.setQuantity(qty);
    }

    @When("user adds the item to the cart")
    public void userAddsItemToCart() {
        productDetailPage.addToCart();
    }

    @Then("{int} item is added to the cart successfully")
    public void verifyCartAddition(Integer item) {
        productDetailPage.verifyCounterCart(item);
    }

    @When("user opens the cart from the top navigation")
    public void userOpensCartFromTopNav() {
        productDetailPage.clickCartIcon();
    }

    @When("user proceeds to checkout")
    public void userProceedsToCheckout() {
        cartPage.clickProceed();
    }

    @When("user logs in with username {string} and password {string}")
    public void userLogin(String username, String password) {
        loginPage.login(username, password);
    }

    @When("user taps to payment with full name {string}, address {string}, city {string}, zip code {string}, and country {string}")
    public void userTapsToPayment(String fullName, String address, String city, String zipCode, String country) {
        checkoutPage.fillCheckoutDetail(fullName, address, city, zipCode, country);
    }

    @When("user reviews the order with full name {string}, card number {string}, exp date {string} and security code {string}")
    public void userReviewOrder(String fullName, String cardNumber, String expDate, String securityCode) {
        reviewOrderPage.fillReviewOrder(fullName, cardNumber, expDate, securityCode);
    }

    @When("user places the order")
    public void userPlaceOrder() {
        placeOrderPage.clickPlaceOrder();
    }

    @When("user continues shopping")
    public void userContinueShopping() {
        completePage.clickContinueShopping();
    }
}
