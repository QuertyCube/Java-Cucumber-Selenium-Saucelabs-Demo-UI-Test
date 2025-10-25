package objectRepository;

import org.openqa.selenium.By;

/**
 * Object repository for Login screen locators.
 */
public final class LoginObject {
    private LoginObject() {
        // Private constructor to prevent instantiation
    }

    // Input fields
    public static final By usernameField = By.id("com.saucelabs.mydemoapp.android:id/nameET");
    public static final By passwordField = By.id("com.saucelabs.mydemoapp.android:id/passwordET");

    // Action buttons
    public static final By loginButton = By.id("com.saucelabs.mydemoapp.android:id/loginBtn");
}
