package pages;

import io.appium.java_client.android.AndroidDriver;
import objectRepository.LoginObject;
import org.openqa.selenium.WebElement;
import utils.WaitUtil;

/**
 * Page object for the Login screen.
 * Encapsulates actions for entering credentials and logging in.
 */
public class LoginPage {
    private final AndroidDriver<WebElement> driver;

    /**
     * Constructor for LoginPage.
     * @param driver the AndroidDriver instance
     */
    public LoginPage(AndroidDriver<WebElement> driver) {
        this.driver = driver;
    }

    /**
     * Enter the username in the login form.
     * @param username the username to enter
     */
    public void setUsername(String username) {
        WebElement usernameField = driver.findElement(LoginObject.usernameField);
        usernameField.sendKeys(username);
    }

    /**
     * Enter the password in the login form.
     * @param password the password to enter
     */
    public void setPassword(String password) {
        WebElement passwordField = driver.findElement(LoginObject.passwordField);
        passwordField.sendKeys(password);
    }

    /**
     * Click the login button.
     */
    public void clickLogin() {
        driver.findElement(LoginObject.loginButton).click();
    }

    /**
     * Perform login with username and password.
     * @param username the username
     * @param password the password
     */
    public void login(String username, String password) {
        setUsername(username);
        setPassword(password);
        clickLogin();
        WaitUtil.waitForSeconds(2);
    }
}
