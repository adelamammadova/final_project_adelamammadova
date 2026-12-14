package ui;

import base.BaseTest;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import pages.CartPage;
import pages.HomePage;
import pages.ProductsPage;

public class CartTest extends BaseTest {
    @Test(groups = {"ui", "smoke"}, priority = 1)
    public void verifyProductIsAddedToCart() {

        ProductsPage productsPage = new HomePage(driver).goToProductsPage();
        String expectedName = productsPage.getFirstProductName();
        String expectedPrice = productsPage.getFirstProductPrice();

        CartPage cartPage = productsPage.addFirstProductToCart().goToCart();

        SoftAssert softAssert = new SoftAssert();
        softAssert.assertEquals(cartPage.getProductName(), expectedName,
                "Product name in cart does not match the product page");
        softAssert.assertEquals(cartPage.getProductPrice(), expectedPrice,
                "Product price in cart does not match the product page");
        softAssert.assertEquals(cartPage.getProductQuantity(), "1",
                "Product quantity in cart is not 1");
        softAssert.assertAll();
    }
}