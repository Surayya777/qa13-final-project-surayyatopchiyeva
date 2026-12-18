package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import java.time.Duration;

public class RegisterPage {

    private final WebDriverWait wait;

    private final By nameInput = By.cssSelector("input[data-qa='signup-name']");
    private final By emailInput = By.cssSelector("input[data-qa='signup-email']");
    private final By signupButton = By.cssSelector("button[data-qa='signup-button']");
    private final By titleMrs = By.id("id_gender2");
    private final By passwordInput = By.id("password");
    private final By dayDropdown = By.id("days");
    private final By monthDropdown = By.id("months");
    private final By yearDropdown = By.id("years");
    private final By firstNameInput = By.id("first_name");
    private final By lastNameInput = By.id("last_name");
    private final By companyInput = By.id("company");
    private final By addressInput = By.id("address1");
    private final By countryDropdown = By.id("country");
    private final By stateInput = By.id("state");
    private final By cityInput = By.id("city");
    private final By zipcodeInput = By.id("zipcode");
    private final By mobileInput = By.id("mobile_number");

    private final By createAccountButton =
            By.cssSelector("button[data-qa='create-account']");
    private final By accountCreatedMessage =
            By.cssSelector("h2[data-qa='account-created']");

    private final By continueButton =
            By.cssSelector("a[data-qa='continue-button']");

    public RegisterPage(WebDriver driver) {
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void startSignup(String name, String email) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(nameInput)).sendKeys(name);
        wait.until(ExpectedConditions.visibilityOfElementLocated(emailInput)).sendKeys(email);
        wait.until(ExpectedConditions.elementToBeClickable(signupButton)).click();
    }
    public void fillAccountInformation(String password) {

        wait.until(ExpectedConditions.elementToBeClickable(titleMrs)).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(passwordInput))
                .sendKeys(password);

        new Select(wait.until(ExpectedConditions.visibilityOfElementLocated(dayDropdown)))
                .selectByValue("8");

        new Select(wait.until(ExpectedConditions.visibilityOfElementLocated(monthDropdown)))
                .selectByValue("3");

        new Select(wait.until(ExpectedConditions.visibilityOfElementLocated(yearDropdown)))
                .selectByValue("1998");
    }
    public void fillAddressInformation() {

        wait.until(ExpectedConditions.visibilityOfElementLocated(firstNameInput))
                .sendKeys("Sara");

        wait.until(ExpectedConditions.visibilityOfElementLocated(lastNameInput))
                .sendKeys("Test");

        wait.until(ExpectedConditions.visibilityOfElementLocated(companyInput))
                .sendKeys("QA");

        wait.until(ExpectedConditions.visibilityOfElementLocated(addressInput))
                .sendKeys("Street 15");

        new Select(wait.until(ExpectedConditions.visibilityOfElementLocated(countryDropdown)))
                .selectByVisibleText("Israel");

        wait.until(ExpectedConditions.visibilityOfElementLocated(stateInput))
                .sendKeys("Telaviv");

        wait.until(ExpectedConditions.visibilityOfElementLocated(cityInput))
                .sendKeys("Jerusalem");

        wait.until(ExpectedConditions.visibilityOfElementLocated(zipcodeInput))
                .sendKeys("888888");

        wait.until(ExpectedConditions.visibilityOfElementLocated(mobileInput))
                .sendKeys("789456123");
    }
    public void createAccount() {
        wait.until(ExpectedConditions
                        .elementToBeClickable(createAccountButton))
                .click();
    }
    public String getAccountCreatedMessage() {
        return wait.until(ExpectedConditions
                        .visibilityOfElementLocated(accountCreatedMessage))
                .getText();
    }

    public void clickContinue() {
        wait.until(ExpectedConditions
                        .elementToBeClickable(continueButton))
                .click();
    }
}