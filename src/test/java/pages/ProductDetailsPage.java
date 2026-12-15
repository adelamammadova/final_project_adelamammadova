package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductDetailsPage extends BasePage{

    private final By productName=By.cssSelector(".product-information h2");
    private final By productPrice=By.cssSelector(".product-information span span");
    private final By category =
            By.xpath("//div[@class='product-information']//p[contains(.,'Category')]");
    private final By availability=
            By.xpath("//div[@class='product-information']//p[contains(.,'Availability')]");
    private final By brand=
            By.xpath("//div[@class='product-information']//p[contains(.,'Brand')]");
    private final By quantityInput = By.id("quantity");
    private final By addToCartButton = By.cssSelector("button.cart");
    private final By viewCartLink = By.cssSelector("#cartModal a[href='/view_cart']");

    public ProductDetailsPage(WebDriver driver) {
        super(driver);
    }
    public String getProductName(){
        return getText(productName);
    }
    public String getProductPrice(){
        return getText(productPrice);
    }
    public String getCategory(){
        return getText(category);
    }
    public String getAvailability(){
        return getText(availability);
    }
    public String getBrand(){
        return getText(brand);
    }
    public ProductDetailsPage setQuantity(String quantity){
        type(quantityInput, quantity);
        return this;
    }
    public ProductDetailsPage addToCart(){
        click(addToCartButton);
        return this;
    }
    public CartPage goToCart(){
        click(viewCartLink);
        return new CartPage(driver);
    }

}
