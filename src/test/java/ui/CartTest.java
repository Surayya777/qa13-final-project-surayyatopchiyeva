package ui;

import base.BaseTest;
import pages.HomePage;
import pages.ProductsPage;
import pages.CartPage;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class CartTest extends BaseTest {

    @Test(groups = {"ui", "smoke"})
    public void verifyAddProductToCart() {

        HomePage homePage = new HomePage(driver);
        homePage.goToProductsPage();

        ProductsPage productsPage = new ProductsPage(driver);
        productsPage.addProductToCart();
        productsPage.viewCart();

        CartPage cartPage = new CartPage(driver);

        SoftAssert softAssert = new SoftAssert();

        softAssert.assertEquals(cartPage.getProductName(),
                "Men Tshirt", "Product name is incorrect!");

        softAssert.assertEquals(cartPage.getProductPrice(),
                "Rs. 400", "Product price is incorrect!");

        softAssert.assertEquals(cartPage.getProductQuantity(),
                "1", "Product quantity is incorrect!");

        softAssert.assertEquals(cartPage.getProductTotal(),
                "Rs. 400", "Total price is incorrect!");

        softAssert.assertAll();
    }

    @Test(groups = {"ui", "regression"})
    public void verifyRemoveProductFromCart() {

        HomePage homePage = new HomePage(driver);
        homePage.goToProductsPage();

        ProductsPage productsPage = new ProductsPage(driver);
        productsPage.addProductToCart();
        productsPage.viewCart();

        CartPage cartPage = new CartPage(driver);

        Assert.assertEquals(cartPage.getProductName(),
                "Men Tshirt", "Product was not added!");

        cartPage.removeProduct();

        Assert.assertTrue(cartPage.isProductRemoved(),
                "Product was not removed from cart!");
    }
}