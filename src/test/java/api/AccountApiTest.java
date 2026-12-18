package api;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.path.json.JsonPath;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.Map;

public class AccountApiTest {

    private String email;
    private final String password = "ApiTest123!";

    @BeforeClass(alwaysRun = true)
    public void setUp() {
        RestAssured.baseURI = "https://automationexercise.com/api";
        email = "api" + System.currentTimeMillis() + "@example.com";
    }

    @Test(groups = {"api", "regression"}, priority = 1)
    public void verifyCreateAccount() {

        Map<String, String> accountData = new HashMap<>();

        accountData.put("name", "Murmur");
        accountData.put("email", email);
        accountData.put("password", password);
        accountData.put("title", "Mrs");
        accountData.put("birth_date", "15");
        accountData.put("birth_month", "5");
        accountData.put("birth_year", "2000");
        accountData.put("firstname", "Murmur");
        accountData.put("lastname", "Test");
        accountData.put("company", "QA Company");
        accountData.put("address1", "Test Street 10");
        accountData.put("address2", "Apartment 5");
        accountData.put("country", "Canada");
        accountData.put("zipcode", "12345");
        accountData.put("state", "Ontario");
        accountData.put("city", "Toronto");
        accountData.put("mobile_number", "1234567890");

        Response response = RestAssured
                .given()
                .formParams(accountData)
                .when()
                .post("/createAccount");

        JsonPath json = new JsonPath(response.asString());

        Assert.assertEquals(response.statusCode(), 200,
                "HTTP status is incorrect!");

        Assert.assertEquals(json.getInt("responseCode"), 201,
                "Response code is incorrect!");

        Assert.assertEquals(json.getString("message"),
                "User created!",
                "Message is incorrect!");
    }
    @Test(groups = {"api", "regression"},
            priority = 2,
            dependsOnMethods = "verifyCreateAccount")
    public void verifyValidLogin() {

        Response response = RestAssured
                .given()
                .formParam("email", email)
                .formParam("password", password)
                .when()
                .post("/verifyLogin");

        JsonPath json = new JsonPath(response.asString());

        Assert.assertEquals(response.statusCode(), 200,
                "HTTP status is incorrect!");

        Assert.assertEquals(json.getInt("responseCode"), 200,
                "Response code is incorrect!");

        Assert.assertEquals(json.getString("message"),
                "User exists!",
                "Message is incorrect!");
    }
    @Test(groups = {"api", "regression"},
            priority = 3,
            dependsOnMethods = "verifyValidLogin")
    public void verifyDeleteAccount() {

        Response response = RestAssured
                .given()
                .contentType("application/x-www-form-urlencoded")
                .formParam("email", email)
                .formParam("password", password)
                .when()
                .delete("/deleteAccount");

        JsonPath json = new JsonPath(response.asString());

        Assert.assertEquals(response.statusCode(), 200,
                "HTTP status is incorrect!");

        Assert.assertEquals(json.getInt("responseCode"), 200,
                "Response code is incorrect!");

        Assert.assertEquals(json.getString("message"),
                "Account deleted!",
                "Message is incorrect!");
    }
}