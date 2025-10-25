package pages;

import io.appium.java_client.android.AndroidDriver;
import objectRepository.CompleteObject;
import utils.WaitUtil;

/**
 * Page object for the Complete screen.
 * Encapsulates actions for continuing shopping after order completion.
 */
public class CompletePage {
    private final AndroidDriver<?> driver;

    /**
     * Constructor for CompletePage.
     * @param driver the AndroidDriver instance
     */
    public CompletePage(AndroidDriver<?> driver) {
        this.driver = driver;
    }

    /**
     * Click the continue shopping button.
     */
    public void clickContinueShopping() {
        driver.findElement(CompleteObject.shoppingButton).click();
        WaitUtil.waitForSeconds(2);
    }
}
