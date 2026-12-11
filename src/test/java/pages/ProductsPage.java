package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductsPage extends BasePage {
    private final By firstProductCard= By.cssSelector(".features_items .single-products");
    private final By firstProductName=By.cssSelector(".features_items .productinfo p");
    private final By firstProductPrice=By.cssSelector(".features_items .productinfo h2");
    private final By firstProductAddToCart=
            By.cssSelector(".features_items .product-overlay a.add-to-cart");
    private final By viewCartLink=By.cssSelector("#cartModal a[href='/view_cart']");

    public ProductsPage(WebDriver driver) {
        super(driver);
    }
    public String getFirstProductName(){
        return getText(firstProductName);
    }
    public String getFirstProductPrice(){
        return getText(firstProductPrice);
    }
    public ProductsPage addFirstProductToCart(){
        hover(firstProductCard);
        click(firstProductAddToCart);
        return this;
    }
    public CartPage goToCart(){
        click(viewCartLink);
        return new CartPage(driver);
    }
}
