package ui;

import base.BaseTest;
import org.openqa.selenium.support.ui.ExpectedConditions;
import pages.HomePage;
import pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test(groups = {"ui", "smoke"})
    public void verifyValidLogin() {

        HomePage homePage = new HomePage(driver);
        homePage.goToLoginPage();

        LoginPage loginPage = new LoginPage(driver);

        loginPage.loginAs(
                System.getenv("TEST_EMAIL"),
                System.getenv("TEST_PASSWORD"));

        Assert.assertEquals(
                homePage.getLoggedInText(),
                "Logged in as Sura",
                "Login was unsuccessful!"
        );
    }
    @DataProvider(name = "invalidLoginData")
    public Object[][] invalidLoginData() {
        return new Object[][] {
                {"murmurmur@mail.com", "zuzuzu"},
                {"abc@outlook.com", "abc123456"},
                {"salamsalam@gmail.com", "sagolsagol"}
        };
    }
    @Test(dataProvider = "invalidLoginData", groups = {"ui", "regression"})
    public void verifyInvalidLogin(String email, String password) {
        HomePage homePage = new HomePage(driver);
        homePage.goToLoginPage();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.loginAs(email, password);

        Assert.assertEquals(
                loginPage.getErrorMessage(),
                "Your email or password is incorrect!",
                "Incorrect login error message!"
        );
    }
    @Test(groups = {"ui", "regression"})
    public void verifyLogout() {
        HomePage homePage = new HomePage(driver);
        homePage.goToLoginPage();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.loginAs(
                System.getenv("TEST_EMAIL"),
                System.getenv("TEST_PASSWORD"));

        homePage.logout();

        wait.until(ExpectedConditions.urlToBe(BASE_URL + "/login"));

        Assert.assertEquals(
                driver.getCurrentUrl(),
                BASE_URL + "/login",
                "Logout was unsuccessful!"
        );
    }
}