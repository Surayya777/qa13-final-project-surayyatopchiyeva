package api;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.path.json.JsonPath;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class ProductApiTest {

    @BeforeClass(alwaysRun = true)
    public void setUp() {
        RestAssured.baseURI = "https://automationexercise.com/api";
    }

    @Test(groups = {"api", "smoke"})
    public void verifyGetAllProducts() {

        Response response = RestAssured
                .given()
                .when()
                .get("/productsList");

        JsonPath json = new JsonPath(response.asString());

        Assert.assertEquals(response.statusCode(), 200,
                "HTTP status is incorrect!");

        Assert.assertEquals(json.getInt("responseCode"), 200,
                "Response code is incorrect!");

        Assert.assertFalse(json.getList("products").isEmpty(),
                "Products list is empty!");
    }
    @Test(groups = {"api", "regression"})
    public void verifyPostAllProducts() {

        Response response = RestAssured
                .given()
                .when()
                .post("/productsList");

        JsonPath json = new JsonPath(response.asString());

        Assert.assertEquals(response.statusCode(), 200,
                "HTTP status is incorrect!");

        Assert.assertEquals(json.getInt("responseCode"), 405,
                "Response code is incorrect!");

        Assert.assertEquals(json.getString("message"),
                "This request method is not supported.",
                "Error message is incorrect!");
    }
    @Test(groups = {"api", "regression"})
    public void verifySearchProduct() {

        Response response = RestAssured
                .given()
                .formParam("search_product", "Tshirt")
                .when()
                .post("/searchProduct");

        JsonPath json = new JsonPath(response.asString());

        Assert.assertEquals(response.statusCode(), 200,
                "HTTP status is incorrect!");

        Assert.assertEquals(json.getInt("responseCode"), 200,
                "Response code is incorrect!");

        java.util.List<String> names =
                json.getList("products.name");

        Assert.assertFalse(names.isEmpty(),
                "Search results are empty!");

        for (String name : names) {
            Assert.assertTrue(
                    name.toLowerCase(java.util.Locale.ROOT)
                            .replace("-", "")
                            .replace(" ", "")
                            .contains("tshirt"),
                    "Incorrect search result: " + name);
        }
    }
    @Test(groups = {"api", "regression"})
    public void verifySearchWithoutParameter() {

        Response response = RestAssured
                .given()
                .when()
                .post("/searchProduct");

        JsonPath json = new JsonPath(response.asString());

        Assert.assertEquals(response.statusCode(), 200,
                "HTTP status is incorrect!");

        Assert.assertEquals(json.getInt("responseCode"), 400,
                "Response code is incorrect!");

        Assert.assertEquals(json.getString("message"),
                "Bad request, search_product parameter is missing in POST request.",
                "Error message is incorrect!");
    }
    @Test(groups = {"api", "smoke"})
    public void verifyGetAllBrands() {

        Response response = RestAssured
                .given()
                .when()
                .get("/brandsList");

        JsonPath json = new JsonPath(response.asString());

        Assert.assertEquals(response.statusCode(), 200,
                "HTTP status is incorrect!");

        Assert.assertEquals(json.getInt("responseCode"), 200,
                "Response code is incorrect!");

        Assert.assertFalse(json.getList("brands").isEmpty(),
                "Brands list is empty!");
    }
}