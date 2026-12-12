package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage{
    private final By emailInput= By.cssSelector("input[data-qa='login-email']");
    private final By passwordInput= By.cssSelector("input[data-qa='login-password']");
    private final By loginButton=By.cssSelector("button[data-qa='login-button']");
    private final By errorMessage=By.xpath("//p[text()='Your email or password is incorrect!']");
    private final By signupErrorMessage = By.xpath("//p[contains(text(),'already exist')]");

    private final By signupNameInput = By.name("name");
    private final By signupEmailInput = By.cssSelector("input[data-qa='signup-email']");
    private final By signupButton = By.cssSelector("button[data-qa='signup-button']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }
    public LoginPage submitInvalidLogin(String email, String password){
        type(emailInput, email);
        type(passwordInput, password);
        click(loginButton);
        return this;
    }
    public String getErrorMessage(){
        return getText(errorMessage);
    }

    private void submitSignupForm(String name, String email){
        type(signupNameInput, name);
        type(signupEmailInput, email);
        click(signupButton);
    }
    public SignupPage startSignup(String name, String email){
        submitSignupForm(name,email);
        return new SignupPage(driver);
    }
    public LoginPage submitSignupExpectingError(String name, String email){
        submitSignupForm(name,email);
        return this;
    }
    public String getSignupErrorMessage() {
        return getText(signupErrorMessage);
    }
    public HomePage loginAs(String email, String password) {
        type(emailInput, email);
        type(passwordInput, password);
        click(loginButton);
        return new HomePage(driver);
    }

}

