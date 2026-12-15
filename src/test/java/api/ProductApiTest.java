package api;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import utils.ApiAssert;
import utils.Config;

import java.util.List;

import static io.restassured.RestAssured.given;

public class ProductApiTest {
    @BeforeClass (alwaysRun = true)
    public void setUp() {
        RestAssured.baseURI = Config.API_URL;
    }
    @Test(groups = {"api", "smoke"})
    public void verifyGetProductsListReturnsProducts(){
        Response response= given().when().get("/productsList");

        Assert.assertEquals(response.getStatusCode(),200,"HTTP status code is not 200");

        JsonPath json = new JsonPath(response.asString());
        Assert.assertEquals(json.getInt("responseCode"),200, "responseCode in body is not 200");

        List<Object> products = json.getList("products");
        Assert.assertFalse(products.isEmpty(),"Products list must not be empty");
    }

    @Test(groups =  {"api", "regression"})
    public void verifyPostToProductsListIsNotSupported(){
        Response response= given().when().post("/productsList");

        JsonPath json = new JsonPath(response.asString());
        Assert.assertEquals(json.getInt("responseCode"),405,"responseCode in body is not 405");
        Assert.assertEquals(json.getString("message"),"This request method is not supported.",
                "Unexpected message for unsupported method");
    }


    @Test(groups={"api", "smoke"})
    public void verifyGetBrandsListReturnsBrands() {
        Response response = given().when().get("/brandsList");

        Assert.assertEquals(response.getStatusCode(), 200, "HTTP status code is not 200");
        JsonPath json = new JsonPath(response.asString());
        Assert.assertEquals(json.getInt("responseCode"), 200, "responseCode in body is not 200");
        Assert.assertFalse(json.getList("brands").isEmpty(), "Brands list must not be empty");
    }

        @DataProvider(name = "searchWords")
        public Object[][] searchWords() {
            return new Object[][]{
                    {"top"},
                    {"tshirt"},
                    {"jean"}
            };
        }


        @Test(dataProvider = "searchWords", groups = {"api", "regression"})
        public void verifySearchProductReturnsResults(String word) {
            Response response = given()
                    .formParam("search_product", word)
                    .when()
                    .post("/searchProduct");

            JsonPath json = new JsonPath(response.asString());
            Assert.assertEquals(json.getInt("responseCode"),200,
                    "responseCode is not 200 for search word: " + word);
            Assert.assertFalse(json.getList("products").isEmpty(),
                    "No products found for search word: "+word);

        }

        @Test(groups={"api","regression"})
        public void verifySearchProductWithoutParameterReturns400(){
        Response response=given().when().post("/searchProduct");

        ApiAssert.assertResponse(response,400,
                "Bad request, search_product parameter is missing in POST request.");

        }




    }

