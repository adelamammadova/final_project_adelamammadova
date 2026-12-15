package ui;

import base.BaseTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import pages.HomePage;
import pages.ProductsPage;
import pages.ProductDetailsPage;

import java.util.List;

public class ProductTest extends BaseTest {
    @DataProvider (name="searchWords")
    public Object[][] searchWords() {
        return new Object[][]{
                {"Saree"},
                {"Jeans"},
                {"T-Shirt"}
        };
    }

    @Test(dataProvider = "searchWords", groups = {"ui","regression"})
    public void verifySearchResultsContainSearchWord(String word) {
        ProductsPage productsPage = new HomePage(driver).goToProductsPage().searchFor(word);

        SoftAssert softAssert = new SoftAssert();
        softAssert.assertTrue(productsPage.getResultTitle().equalsIgnoreCase("Searched Products"),
                "Searched products title is not displayed for word: "+ word);
        List<String> names = productsPage.getProductNames();
        softAssert.assertFalse(names.isEmpty(),"No products found for word: " + word);

        for (String name : names) {
            softAssert.assertTrue(name.toLowerCase().contains(word.toLowerCase()),
                    "Product '" + name + "' does not contain search word: " + word);
        }
        softAssert.assertAll();
    }

    @Test(groups =  {"ui", "regression"})
    public void verifyProductDetailsAreDisplayed(){
        ProductsPage productsPage = new HomePage(driver).goToProductsPage();
    String expectedName=productsPage.getFirstProductName();
    String expectedPrice=productsPage.getFirstProductPrice();

    ProductDetailsPage details=productsPage.openFirstProductDetails();

    SoftAssert softAssert=new SoftAssert();
    softAssert.assertEquals(details.getProductName(),expectedName,
            "Product name on details page does not match the list");
    softAssert.assertEquals(details.getProductPrice(),expectedPrice,
            "Product price on details page does not match the list");
    softAssert.assertTrue(details.getCategory().startsWith("Category:"),
            "Category is not displayed. Actual:"  + details.getCategory());
    softAssert.assertTrue(details.getAvailability().startsWith("Availability:"),
            "Availability is not displayed. Actual: "+ details.getAvailability());
    softAssert.assertTrue(details.getBrand().startsWith("Brand"),
            "Brand is not displayed. Actual: "+details.getBrand());
    softAssert.assertAll();
    }


}
