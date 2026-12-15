package ui;

import base.BaseTest;
import org.testng.Assert;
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

    @Test(groups =  {"ui", "regression"},priority =  2)
    public void verifyProductQuantityInCart(){
        CartPage cartPage =new HomePage(driver )
                .goToProductsPage()
                .openFirstProductDetails()
                .setQuantity("4")
                .addToCart()
                .goToCart();
        Assert.assertEquals(cartPage.getProductQuantity(),"4",
                "Product quantity in cart is not 4");
    }

    @Test (groups={"ui", "regression"},priority =  3)
    public void verifyProductCanBeRemovedFromCart(){
        CartPage cartPage =new HomePage(driver)
                .goToProductsPage()
                .addFirstProductToCart()
                .goToCart()
                .removeProduct();
        Assert.assertTrue(cartPage.getEmptyCartMessage().contains("Cart is empty!"),
                "Empty cart message is not displayed after removing the product");
    }
}