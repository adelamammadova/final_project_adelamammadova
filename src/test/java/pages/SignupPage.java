package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


public class SignupPage extends BasePage{
    private final By mrsRadio = By.id("id_gender2");
    private final By passwordInput = By.id("password");
    private final By daysSelect = By.id("days");
    private final By monthsSelect = By.id("months");
    private final By yearsSelect = By.id("years");
    private final By newsletterCheckbox = By.id("newsletter");
    private final By optionCheckbox = By.id("optin");
    private final By firstNameInput = By.id("first_name");
    private final By lastNameInput = By.id("last_name");
    private final By addressInput = By.id("address1");
    private final By countrySelect = By.id("country");
    private final By stateInput = By.id("state");
    private final By cityInput = By.id("city");
    private final By zipcodeInput = By.id("zipcode");
    private final By mobileInput = By.id("mobile_number");
    private final By createAccountButton = By.cssSelector("button[data-qa='create-account']");

    public SignupPage(WebDriver driver) {
        super(driver);
    }
    public SignupPage selectMrs() {
        click(mrsRadio);
        return this;
    }
    public SignupPage enterPassword(String password) {
        type(passwordInput, password);
        return this;
    }
    public SignupPage selectBirthDate(String day, String month, String year) {
        selectByValue(daysSelect, day);
        selectByValue(monthsSelect, month);
        selectByValue(yearsSelect, year);
        return this;
    }
    public SignupPage subscribeToOffer() {
        click(newsletterCheckbox);
        click(optionCheckbox);
        return this;
    }
    public SignupPage fillName(String firstName, String lastName) {
        type(firstNameInput, firstName);
        type(lastNameInput, lastName);
        return this;
    }
    public SignupPage fillAddress(String  address, String country, String state,
                                  String city, String zipcode, String mobile) {
        type(addressInput, address);
        selectByValue(countrySelect, country);
        type(stateInput, state);
        type(cityInput, city);
        type(zipcodeInput, zipcode);
        type(mobileInput, mobile);
        return this;
    }
    public AccountCreatedPage clickCreateAccount(){
        click(createAccountButton);
        return new AccountCreatedPage(driver);
    }

}
