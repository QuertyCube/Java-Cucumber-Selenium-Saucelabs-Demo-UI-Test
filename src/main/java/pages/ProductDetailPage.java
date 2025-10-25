package pages;

import io.appium.java_client.android.AndroidDriver;
import objectRepository.ProductDetailObject;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import utils.WaitUtil;

/**
 * Page object for the Product Detail screen.
 * Encapsulates actions for selecting product options and adding to cart.
 */
public class ProductDetailPage {
    private final AndroidDriver<WebElement> driver;

    /**
     * Constructor for ProductDetailPage.
     * @param driver the AndroidDriver instance
     */
    public ProductDetailPage(AndroidDriver<WebElement> driver) {
        this.driver = driver;
    }

    /**
     * Select a color for the product.
     * @param color the color name
     */
    public void selectColor(String color) {
        driver.findElement(ProductDetailObject.colorByName(color)).click();
    }

    /**
     * Set the desired quantity for the product.
     * @param qty the quantity to set
     */
    public void setQuantity(int qty) {
        WebElement qtyField = driver.findElement(ProductDetailObject.quantity);
        String currentQtyText = qtyField.getText();
        int currentQty = Integer.parseInt(currentQtyText);

        while (currentQty < qty) {
            driver.findElement(ProductDetailObject.addQuantity).click();
            currentQty++;
        }
    }

    /**
     * Add the product to the cart.
     */
    public void addToCart() {
        driver.findElement(ProductDetailObject.addToCartButton).click();
    }

    /**
     * Verify the cart counter matches the expected quantity.
     * @param expectedQty the expected quantity in the cart
     */
    public void verifyCounterCart(int expectedQty) {
        WebElement quantity = driver.findElement(ProductDetailObject.counterCart);
        String currentQuantityText = quantity.getText();
        int currentQty = Integer.parseInt(currentQuantityText);

        Assert.assertEquals(currentQty, expectedQty, "Expected cart quantity: " + expectedQty + ", but found: " + currentQty);
    }

    /**
     * Click the cart icon to view the cart.
     */
    public void clickCartIcon() {
        driver.findElement(ProductDetailObject.cartIcon).click();
        WaitUtil.waitForSeconds(2);
    }
}
