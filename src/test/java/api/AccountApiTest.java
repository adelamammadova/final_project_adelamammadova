package api;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import utils.ApiAssert;
import utils.Config;
import utils.TestDataUtil;
import utils.UserApi;

import java.util.Map;

import static io.restassured.RestAssured.given;

public class AccountApiTest {
    private static final String PASSWORD = "Test@12345";
    private String email;

    @BeforeClass  (alwaysRun = true)
    public void setUp() {
        RestAssured.baseURI = Config.API_URL;
        email = TestDataUtil.generateUniqueEmail();

    }

    @AfterClass   (alwaysRun = true)
    public void cleanUp() {
        UserApi.deleteAccount(email, PASSWORD);
    }

    @Test(groups =  {"api", "smoke"})
    public void verifyCreateAccount(){
        Response response = given()
                .formParams(UserApi.buildAccountParams(email, PASSWORD))
                .when()
                .post("/createAccount");

        ApiAssert.assertResponse(response, 201, "User created!");
    }

    @Test(groups = {"api","smoke"}, dependsOnMethods =  "verifyCreateAccount")
    public void verifyLoginWithValidCredentials(){
        Response response=given()
                .formParam("email", email)
                .formParam("password",PASSWORD)
                .when()
                .post("/verifyLogin");

        ApiAssert.assertResponse(response, 200, "User exists!");
    }

    @Test(groups = {"api", "regression"})
    public void verifyLoginWithUnknownUserReturns404(){
        Response response=given()
                .formParam("email", TestDataUtil.generateUniqueEmail())
                .formParam("password",PASSWORD)
                .when()
                .post("/verifyLogin");
        ApiAssert.assertResponse(response, 404, "User not found!");
    }

    @Test(groups = {"api", "regression"}, dependsOnMethods = "verifyLoginWithValidCredentials")
    public void verifyGetUserDetailByEmail() {
        Response response = given()
                .queryParam("email", email)
                .when()
                .get("/getUserDetailByEmail");

        JsonPath json = new JsonPath(response.asString());
        SoftAssert softAssert = new SoftAssert();
        softAssert.assertEquals(json.getInt("responseCode"), 200,
                "responseCode is not 200. Body: " + response.asString());
        softAssert.assertEquals(json.getString("user.email"), email, "Email in response does not match");
        softAssert.assertAll();
    }


    @Test(groups={"api","regresion"}, dependsOnMethods = "verifyGetUserDetailByEmail")
    public void verifyUpdateAccount(){
        Map<String, String> params=UserApi.buildAccountParams(email, PASSWORD);
        params.put("city", "Baku");

        Response response=given()
                .formParams(params)
                .when()
                .put("/updateAccount");

        ApiAssert.assertResponse(response,200, "User updated!");
    }


    @Test(groups = {"api","smoke"}, dependsOnMethods = "verifyUpdateAccount")
    public void verifyDeleteAccount(){
        Response response=given()
                .formParam("email",email)
                .formParam("password",PASSWORD)
                .when()
                .delete("/deleteAccount");

        ApiAssert.assertResponse(response,200, "Account deleted!");
    }

}
