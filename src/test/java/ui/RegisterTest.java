package ui;

import base.BaseTest;
import pages.HomePage;
import pages.RegisterPage;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class RegisterTest extends BaseTest {

    @Test(groups = {"ui", "regression"})
    public void verifyRegisterUser() {

        String name = "Murmur";
        String email = "test" + System.currentTimeMillis() + "@example.com";
        String password = "Test12345";

        HomePage homePage = new HomePage(driver);
        homePage.goToLoginPage();

        RegisterPage registerPage = new RegisterPage(driver);

        registerPage.startSignup(name, email);
        registerPage.fillAccountInformation(password);
        registerPage.fillAddressInformation();
        registerPage.createAccount();

        SoftAssert softAssert = new SoftAssert();

        softAssert.assertEquals(
                registerPage.getAccountCreatedMessage(),
                "ACCOUNT CREATED!",
                "Account was not created!"
        );

        registerPage.clickContinue();

        softAssert.assertEquals(
                homePage.getLoggedInText(),
                "Logged in as " + name,
                "User was not logged in!"
        );

        softAssert.assertAll();
    }
}