package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class CartPage {

    private final WebDriverWait wait;

    private final By productRow = By.id("product-2");

    private final By productName =
            By.cssSelector("#product-2 .cart_description h4 a");

    private final By productPrice =
            By.cssSelector("#product-2 .cart_price");

    private final By productQuantity =
            By.cssSelector("#product-2 .cart_quantity");

    private final By productTotal =
            By.cssSelector("#product-2 .cart_total");

    private final By deleteButton =
            By.cssSelector("#product-2 .cart_quantity_delete");

    public CartPage(WebDriver driver) {
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public String getProductName() {
        return wait.until(ExpectedConditions
                .visibilityOfElementLocated(productName)).getText();
    }

    public String getProductPrice() {
        return wait.until(ExpectedConditions
                .visibilityOfElementLocated(productPrice)).getText();
    }

    public String getProductQuantity() {
        return wait.until(ExpectedConditions
                .visibilityOfElementLocated(productQuantity)).getText();
    }

    public String getProductTotal() {
        return wait.until(ExpectedConditions
                .visibilityOfElementLocated(productTotal)).getText();
    }

    public void removeProduct() {
        wait.until(ExpectedConditions
                .elementToBeClickable(deleteButton)).click();
    }

    public boolean isProductRemoved() {
        return wait.until(ExpectedConditions
                .invisibilityOfElementLocated(productRow));
    }
}