package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


public class HomePage extends BasePage{
    private final By signLoginLink=By.cssSelector("a[href='/login']");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public LoginPage goToLoginPage(){
        click(signLoginLink);
        return new LoginPage(driver);
    }
}
