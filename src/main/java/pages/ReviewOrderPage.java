package pages;

import io.appium.java_client.android.AndroidDriver;
import objectRepository.ReviewOrderObject;
import org.openqa.selenium.WebElement;
import utils.WaitUtil;

/**
 * Page object for the Review Order screen.
 * Encapsulates actions and field entry for reviewing an order.
 */
public class ReviewOrderPage {
    private final AndroidDriver driver;

    /**
     * Constructor for ReviewOrderPage.
     * @param driver the AndroidDriver instance
     */
    public ReviewOrderPage(AndroidDriver driver) {
        this.driver = driver;
    }

    // --- Field entry methods ---

    /**
     * Enter the full name in the review order form.
     */
    public void setFullName(String fullName) {
        WebElement fullNameField = driver.findElement(ReviewOrderObject.fullNameField);
        fullNameField.sendKeys(fullName);
    }

    /**
     * Enter the card number in the review order form.
     */
    public void setCardNumber(String cardNumber) {
        WebElement cardNumberField = driver.findElement(ReviewOrderObject.cardNumberField);
        cardNumberField.sendKeys(cardNumber);
    }

    /**
     * Enter the expiration date in the review order form.
     */
    public void setExpDate(String expDate) {
        WebElement expDateField = driver.findElement(ReviewOrderObject.expDateField);
        expDateField.sendKeys(expDate);
    }

    /**
     * Enter the security code in the review order form.
     */
    public void setSecurityCode(String securityCode) {
        WebElement securityCodeField = driver.findElement(ReviewOrderObject.securityCodeField);
        securityCodeField.sendKeys(securityCode);
    }

    // --- Action methods ---

    /**
     * Click the Review Order button.
     */
    public void clickReviewOrderButton() {
        driver.findElement(ReviewOrderObject.reviewOrderButton).click();
    }

    /**
     * Fill all fields and submit the review order form.
     */
    public void fillReviewOrder(String fullName, String cardNumber, String expDate, String securityCode) {
        setFullName(fullName);
        setCardNumber(cardNumber);
        setExpDate(expDate);
        setSecurityCode(securityCode);
        clickReviewOrderButton();
        WaitUtil.waitForSeconds(2);
    }
}
