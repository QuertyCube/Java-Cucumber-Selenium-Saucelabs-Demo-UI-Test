package pages;

import io.appium.java_client.android.AndroidDriver;
import objectRepository.CheckoutObject;
import org.openqa.selenium.WebElement;
import utils.WaitUtil;

/**
 * Page object for the Checkout screen.
 * Encapsulates actions for entering checkout details and proceeding to payment.
 */
public class CheckoutPage {
    private final AndroidDriver<WebElement> driver;

    /**
     * Constructor for CheckoutPage.
     * @param driver the AndroidDriver instance
     */
    public CheckoutPage(AndroidDriver<WebElement> driver) {
        this.driver = driver;
    }

    /**
     * Enter the full name in the checkout form.
     */
    public void setFullName(String fullName) {
        WebElement fullNameField = driver.findElement(CheckoutObject.fullNameField);
        fullNameField.sendKeys(fullName);
    }

    /**
     * Enter the address in the checkout form.
     */
    public void setAddress(String address) {
        WebElement addressField = driver.findElement(CheckoutObject.addressField);
        addressField.sendKeys(address);
    }

    /**
     * Enter the city in the checkout form.
     */
    public void setCity(String city) {
        WebElement cityField = driver.findElement(CheckoutObject.cityField);
        cityField.sendKeys(city);
    }

    /**
     * Enter the zip code in the checkout form.
     */
    public void setZipCode(String zipCode) {
        WebElement zipCodeField = driver.findElement(CheckoutObject.zipCodeField);
        zipCodeField.sendKeys(zipCode);
    }

    /**
     * Enter the country in the checkout form.
     */
    public void setCountry(String country) {
        WebElement countryField = driver.findElement(CheckoutObject.countryField);
        countryField.sendKeys(country);
    }

    /**
     * Click the button to proceed to payment.
     */
    public void clickToPaymentButton() {
        driver.findElement(CheckoutObject.toPaymentButton).click();
    }

    /**
     * Fill all checkout details and proceed to payment.
     */
    public void fillCheckoutDetail(String fullName, String address, String city, String zipCode, String country) {
        setFullName(fullName);
        setAddress(address);
        setCity(city);
        setZipCode(zipCode);
        setCountry(country);
        clickToPaymentButton();
        WaitUtil.waitForSeconds(2);
    }
}
