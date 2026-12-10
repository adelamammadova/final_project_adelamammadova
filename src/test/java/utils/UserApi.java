package utils;

import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.testng.Reporter;

import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.given;

public class UserApi {

    public static final String API_URL = "https://automationexercise.com/api";

    public static Map<String, String> buildAccountParams(String email, String password) {
        Map<String, String> params = new HashMap<>();
        params.put("name", "Adela");
        params.put("email", email);
        params.put("password", password);
        params.put("title", "Mrs");
        params.put("birth_date", "10");
        params.put("birth_month", "5");
        params.put("birth_year", "1995");
        params.put("firstname", "Adela");
        params.put("lastname", "Tester");
        params.put("company", "QA Company");
        params.put("address1", "Nizami street 1");
        params.put("address2", "Apt 1");
        params.put("country", "Canada");
        params.put("zipcode", "12345");
        params.put("state", "Ontario");
        params.put("city", "Toronto");
        params.put("mobile_number", "501234567");

        return params;
    }

    public static void createAccount(String email, String password) {

        Response response = given()
                .baseUri(API_URL)
                .formParams(buildAccountParams(email, password))
                .when()
                .post("/createAccount");

        int code = new JsonPath(response.asString()).getInt("responseCode");
        if (code != 201) {
            throw new IllegalStateException("Account was not created for " + email
                    + ". Response: " + response.asString());
        }
        Reporter.log("Account created via API: " + email, true);
    }

    public static void deleteAccount(String email, String password) {
        Response response = given()
                .baseUri(API_URL)
                .formParam("email", email)
                .formParam("password", password)
                .when()
                .delete("/deleteAccount");

        Reporter.log("Delete account " + email + " -> " + response.asString(), true);
    }
}