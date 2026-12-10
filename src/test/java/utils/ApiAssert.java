package utils;

import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.testng.Assert;

public class ApiAssert {
    public static void assertResponse(Response response, int expectedCode, String expectedMessage) {
        JsonPath json=new JsonPath(response.asString());
        Assert.assertEquals(json.getInt("responseCode"),expectedCode,
                "Unexpected responseCode. Body: " + response.asString());
        Assert.assertEquals(json.getString("message"),expectedMessage,
                "Unexpected message. Body: " + response.asString());
    }
}
