package pages;

import io.appium.java_client.android.AndroidDriver;
import objectRepository.HomeObject;
import org.openqa.selenium.WebElement;
import utils.WaitUtil;

/**
 * Page object for the Home screen.
 * Encapsulates actions for selecting products from the home page.
 */
public class HomePage {
    private final AndroidDriver<WebElement> driver;

    /**
     * Constructor for HomePage.
     * @param driver the AndroidDriver instance
     */
    public HomePage(AndroidDriver<WebElement> driver) {
        this.driver = driver;
    }

    /**
     * Select a product by name from the home page.
     * @param productName the name of the product to select
     */
    public void selectProduct(String productName) {
        WebElement product = driver.findElement(HomeObject.productByName(productName));
        product.click();
        WaitUtil.waitForSeconds(2);
    }
}
