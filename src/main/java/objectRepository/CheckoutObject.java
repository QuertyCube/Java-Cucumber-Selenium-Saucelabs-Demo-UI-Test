package objectRepository;

import org.openqa.selenium.By;

/**
 * Object repository for Checkout screen locators.
 */
public final class CheckoutObject {
    private CheckoutObject() {
        // Private constructor to prevent instantiation
    }

    // Form fields
    public static final By fullNameField = By.id("com.saucelabs.mydemoapp.android:id/fullNameET");
    public static final By addressField = By.id("com.saucelabs.mydemoapp.android:id/address1ET");
    public static final By cityField = By.id("com.saucelabs.mydemoapp.android:id/cityET");
    public static final By zipCodeField = By.id("com.saucelabs.mydemoapp.android:id/zipET");
    public static final By countryField = By.id("com.saucelabs.mydemoapp.android:id/countryET");

    // Navigation
    public static final By toPaymentButton = By.id("com.saucelabs.mydemoapp.android:id/paymentBtn");
}
