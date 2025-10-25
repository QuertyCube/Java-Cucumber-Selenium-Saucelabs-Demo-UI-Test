package utils;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.DesiredCapabilities;

import java.net.MalformedURLException;
import java.net.URL;

/**
 * Factory class for managing the AndroidDriver instance.
 * Provides static methods to initialize, retrieve, and quit the driver.
 */
public class DriverFactory {
    private static AndroidDriver<WebElement> driver;

    /**
     * Initializes the AndroidDriver with desired capabilities.
     * @return the initialized AndroidDriver instance
     * @throws MalformedURLException if the Appium server URL is invalid
     */
    public static AndroidDriver<WebElement> initializeDriver() throws MalformedURLException {
        DesiredCapabilities caps = new DesiredCapabilities();
        caps.setCapability("platformName", "Android");
        caps.setCapability("deviceName", "Pixel8");
        caps.setCapability("automationName", "uiautomator2");
        caps.setCapability("platformVersion", "14");
        caps.setCapability("app", System.getProperty("user.dir") + "/apk/mda-1.0.13-15.apk");
        caps.setCapability("appPackage", "com.saucelabs.mydemoapp.android");
        caps.setCapability("appActivity", "com.saucelabs.mydemoapp.android.view.activities.SplashActivity");

        driver = new AndroidDriver<>(new URL("http://127.0.0.1:4723"), caps);
        return driver;
    }

    /**
     * Returns the current AndroidDriver instance.
     * @return the AndroidDriver instance, or null if not initialized
     */
    public static AndroidDriver<WebElement> getDriver() {
        return driver;
    }

    /**
     * Quits the AndroidDriver and releases resources.
     */
    public static void quitDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}
