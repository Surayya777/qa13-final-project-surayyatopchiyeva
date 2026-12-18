package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

public class HomePage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By loginLink =
            By.cssSelector("a[href='/login']");
    private final By loggedInText =
            By.xpath("//a[contains(., 'Logged in as')]");

    private final By logoutLink = By.cssSelector("a[href='/logout']");
    private final By productsLink = By.cssSelector("a[href='/products']");

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(
                driver, Duration.ofSeconds(10));
    }

    public void goToLoginPage() {
        wait.until(ExpectedConditions
                .elementToBeClickable(loginLink)).click();
    }
    public String getLoggedInText() {
        return wait.until(ExpectedConditions
                        .visibilityOfElementLocated(loggedInText))
                .getText();
    }
    public void logout() {
        wait.until(ExpectedConditions
                        .elementToBeClickable(logoutLink))
                .click();
    }
    public void goToProductsPage() {
        wait.until(ExpectedConditions
                        .elementToBeClickable(productsLink))
                .click();
    }
}