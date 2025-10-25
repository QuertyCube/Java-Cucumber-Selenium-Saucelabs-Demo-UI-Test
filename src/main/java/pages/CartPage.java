package pages;

import io.appium.java_client.android.AndroidDriver;
import objectRepository.CartObject;
import utils.WaitUtil;

/**
 * Page object for the Cart screen.
 * Encapsulates actions for proceeding to checkout from the cart.
 */
public class CartPage {
    private final AndroidDriver<?> driver;

    /**
     * Constructor for CartPage.
     * @param driver the AndroidDriver instance
     */
    public CartPage(AndroidDriver<?> driver) {
        this.driver = driver;
    }

    /**
     * Click the proceed button to continue to checkout.
     */
    public void clickProceed() {
        driver.findElement(CartObject.proceedBtn).click();
        WaitUtil.waitForSeconds(2);
    }
}
