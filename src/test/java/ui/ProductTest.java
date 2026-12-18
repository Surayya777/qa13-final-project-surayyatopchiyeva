package ui;

import base.BaseTest;
import pages.HomePage;
import pages.ProductsPage;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.util.List;
import java.util.Locale;

public class ProductTest extends BaseTest {

    @Test(groups = {"ui", "regression"})
    public void verifySearchProduct() {

        HomePage homePage = new HomePage(driver);
        homePage.goToProductsPage();

        ProductsPage productsPage = new ProductsPage(driver);
        productsPage.searchProduct("Tshirt");

        Assert.assertTrue(
                productsPage.isSearchedProductsVisible(),
                "Searched Products title is not visible!"
        );

        List<String> names = productsPage.getProductNames();

        Assert.assertFalse(
                names.isEmpty(),
                "Search results are empty!"
        );

        for (String name : names) {
            Assert.assertTrue(
                    name.toLowerCase(Locale.ROOT)
                            .replace("-", "")
                            .replace(" ", "")
                            .contains("tshirt"),
                    "Incorrect search result: " + name
            );
        }
        }
    @Test(groups = {"ui", "regression"})
    public void verifyProductDetails() {

        HomePage homePage = new HomePage(driver);
        homePage.goToProductsPage();

        ProductsPage productsPage = new ProductsPage(driver);
        productsPage.viewProductDetails();

        SoftAssert softAssert = new SoftAssert();

        softAssert.assertEquals(
                productsPage.getDetailName(),
                "Men Tshirt",
                "Product name is incorrect!"
        );

        softAssert.assertEquals(
                productsPage.getDetailCategory(),
                "Category: Men > Tshirts",
                "Category is incorrect!"
        );

        softAssert.assertEquals(
                productsPage.getDetailPrice(),
                "Rs. 400",
                "Price is incorrect!"
        );

        softAssert.assertEquals(
                productsPage.getDetailAvailability(),
                "Availability: In Stock",
                "Availability is incorrect!"
        );

        softAssert.assertEquals(
                productsPage.getDetailCondition(),
                "Condition: New",
                "Condition is incorrect!"
        );

        softAssert.assertEquals(
                productsPage.getDetailBrand(),
                "Brand: H&M",
                "Brand is incorrect!"
        );

        softAssert.assertAll();
    }
    }
