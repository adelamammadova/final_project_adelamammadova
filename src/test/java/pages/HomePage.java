package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


public class HomePage extends BasePage{
    private final By signLoginLink=By.cssSelector("a[href='/login']");
    private final By loggedInLabel = By.xpath("//a[contains(.,'Logged in as')]");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public LoginPage goToLoginPage(){
        click(signLoginLink);
        return new LoginPage(driver);
    }
    public String getLoggedInText() {
        return getText(loggedInLabel);
    }
    private final By logoutLink = By.cssSelector("a[href='/logout']");

    public LoginPage logout() {
        click(logoutLink);
        return new LoginPage(driver);
    }
    protected final By productsLink=By.cssSelector("a[href='/products']");
    public ProductsPage goToProductsPage(){
        click(productsLink);
        return new ProductsPage(driver);
    }
}
