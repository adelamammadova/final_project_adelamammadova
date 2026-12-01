package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage{
    private final By emailInput= By.cssSelector("input[data-qa='login-email']");
    private final By PasswordInput= By.cssSelector("input[data-qa='login-password']");
    private final By loginButton=By.cssSelector("button[data-qa='login-button']");
    private final By errorMessage=By.xpath("//p[text()='Your email or password is incorrect!']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }
    public LoginPage submitInvalidLogin(String email, String password){
        type(emailInput, email);
        type(PasswordInput, password);
        click(loginButton);
        return this;
    }
    public String getErrorMessage(){
        return getText(errorMessage);
    }
}

