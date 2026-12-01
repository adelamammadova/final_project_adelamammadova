package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


public class AccountCreatedPage extends BasePage {
    private final By accountCreatedTitle=By.xpath("//b[text()='Account Created!']");
    private final By continueButton=By.cssSelector("a[data-qa='continue-button']");

    public AccountCreatedPage(WebDriver driver){
        super(driver);
    }
    public String getTitleText() {
        return getText(accountCreatedTitle);
    }
    public HomePage clickContinue(){
        click(continueButton);
        return new HomePage(driver) ;
    }
}
