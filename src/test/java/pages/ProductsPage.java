package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.util.ArrayList;
import java.util.List;

public class ProductsPage extends BasePage {
    private final By firstProductCard= By.cssSelector(".features_items .single-products");
    private final By firstProductName=By.cssSelector(".features_items .productinfo p");
    private final By firstProductPrice=By.cssSelector(".features_items .productinfo h2");
    private final By firstProductAddToCart=
            By.cssSelector(".features_items .product-overlay a.add-to-cart");
    private final By viewCartLink=By.cssSelector("#cartModal a[href='/view_cart']");
    private final By searchInput=By.id("search_product");
    private final By searchButton=By.id("submit_search");
    private final By resultsTitle=By.cssSelector(".features_items h2.title");
    private final By productNames=By.cssSelector(".features_items .productinfo p");
    private final By firstProductViewLink=By.cssSelector(".features_items a[href^='/product_details']");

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
    public ProductsPage searchFor(String word){
        type(searchInput,word);
        click(searchButton);
        wait.until(ExpectedConditions.urlContains("search="));
        return this;
    }
    public String getResultTitle(){
        return getText(resultsTitle);
    }
    public List<String> getProductNames(){
        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(productNames));
        List<String> names=new ArrayList<>();
        for (WebElement element : driver.findElements(productNames)) {
            names.add(element.getText());
        }
        return names;
    }

    public ProductDetailsPage openFirstProductDetails() {
        String path = getDomAttribute(firstProductViewLink, "href");
        openPage(path);
        return new ProductDetailsPage(driver);
    }
}
