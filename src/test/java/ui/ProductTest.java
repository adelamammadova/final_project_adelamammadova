package ui;

import base.BaseTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import pages.HomePage;
import pages.ProductsPage;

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

}
