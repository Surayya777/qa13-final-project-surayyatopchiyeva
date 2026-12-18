package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.TimeoutException;
import java.time.Duration;
import java.util.List;
import java.util.ArrayList;

public class ProductsPage {

    private final WebDriver driver;
    private final WebDriverWait wait;
    private final Actions actions;

    // Locators
    private final By product = By.cssSelector(
            ".single-products:has(a[data-product-id='2'])");

    private final By addToCartButton = By.cssSelector(
            ".product-overlay a[data-product-id='2']");
    private final By viewCartLink =
            By.cssSelector("#cartModal a[href='/view_cart']");
    private final By searchInput =
            By.xpath("//input[@id='search_product']");

    private final By searchButton =
            By.xpath("//button[@id='submit_search']");

    private final By searchedProductsTitle =
            By.xpath("//h2[normalize-space()='Searched Products']");

    private final By productNames =
            By.cssSelector(".productinfo p");
    private final By viewProductLink =
            By.xpath("//a[@href='/product_details/2']");

    private final By detailName =
            By.cssSelector(".product-information h2");

    private final By detailCategory =
            By.xpath("//div[@class='product-information']/p[contains(.,'Category:')]");

    private final By detailPrice =
            By.cssSelector(".product-information span span");

    private final By detailAvailability =
            By.xpath("//p[b='Availability:']");

    private final By detailCondition =
            By.xpath("//p[b='Condition:']");

    private final By detailBrand =
            By.xpath("//p[b='Brand:']");

    // Constructor
    public ProductsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        this.actions = new Actions(driver);
    }

    public void addProductToCart() {


        WebElement productElement = wait.until(
                ExpectedConditions.visibilityOfElementLocated(product));

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center'});",
                productElement);

        actions.moveToElement(productElement).perform();

        wait.until(ExpectedConditions
                        .elementToBeClickable(addToCartButton))
                .click();
    }
    public void viewCart() {
        wait.until(ExpectedConditions
                        .elementToBeClickable(viewCartLink))
                .click();
    }
    public void closeAdIfPresent() {
        WebDriverWait adWait =
                new WebDriverWait(driver, Duration.ofSeconds(5));

        try {
            adWait.until(ExpectedConditions
                    .frameToBeAvailableAndSwitchToIt(
                            By.cssSelector("iframe[id^='aswift_']")));

            adWait.until(ExpectedConditions
                    .frameToBeAvailableAndSwitchToIt(
                            By.id("google_esf")));

            adWait.until(ExpectedConditions
                    .elementToBeClickable(
                            By.id("dismiss-button"))).click();

        } catch (TimeoutException e) {
            System.out.println("Ad close button was not found.");
        } finally {
            driver.switchTo().defaultContent();
        }
    }
    public void searchProduct(String keyword) {
        wait.until(ExpectedConditions
                        .visibilityOfElementLocated(searchInput))
                .sendKeys(keyword);

        wait.until(ExpectedConditions
                        .elementToBeClickable(searchButton))
                .click();
    }

    public boolean isSearchedProductsVisible() {
        return wait.until(ExpectedConditions
                        .visibilityOfElementLocated(searchedProductsTitle))
                .isDisplayed();
    }

    public List<String> getProductNames() {
        List<WebElement> elements = wait.until(
                ExpectedConditions
                        .visibilityOfAllElementsLocatedBy(productNames));

        List<String> names = new ArrayList<>();

        for (WebElement element : elements) {
            names.add(element.getText());
        }

        return names;
    }
    public void viewProductDetails() {
        wait.until(ExpectedConditions
                        .elementToBeClickable(viewProductLink))
                .click();
    }

    public String getDetailName() {
        return wait.until(ExpectedConditions
                        .visibilityOfElementLocated(detailName))
                .getText();
    }

    public String getDetailCategory() {
        return wait.until(ExpectedConditions
                        .visibilityOfElementLocated(detailCategory))
                .getText();
    }

    public String getDetailPrice() {
        return wait.until(ExpectedConditions
                        .visibilityOfElementLocated(detailPrice))
                .getText();
    }

    public String getDetailAvailability() {
        return wait.until(ExpectedConditions
                        .visibilityOfElementLocated(detailAvailability))
                .getText();
    }

    public String getDetailCondition() {
        return wait.until(ExpectedConditions
                        .visibilityOfElementLocated(detailCondition))
                .getText();
    }

    public String getDetailBrand() {
        return wait.until(ExpectedConditions
                        .visibilityOfElementLocated(detailBrand))
                .getText();
    }
}