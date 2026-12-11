package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage extends BasePage{
    private final By productName=By.cssSelector("td.cart_description h4 a");
    private final By productPrice = By.cssSelector("td.cart_price p");
    private final By productQuantity = By.cssSelector("td.cart_quantity button");

    public CartPage(WebDriver driver) {
        super(driver);
    }
    public String getProductName() {
        return getText(productName);
    }
    public String getProductPrice() {
        return getText(productPrice);
    }

    public String getProductQuantity() {
        return getText(productQuantity);
    }


}
