package ui;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;
import utils.TestDataUtil;
import utils.UserApi;

public class LoginTest extends BaseTest {

    private static final String PASSWORD = "Test@12345";
    private String email;

    @BeforeClass(alwaysRun = true)
    public void createTestUser() {
        email = TestDataUtil.generateUniqueEmail();
        UserApi.createAccount(email, PASSWORD);
    }

    @AfterClass(alwaysRun = true)
    public void deleteTestUser() {
        UserApi.deleteAccount(email, PASSWORD);
    }

    @Test(groups = {"ui", "smoke"}, priority = 1)
    public void verifyErrorOnInvalidLogin() {
        LoginPage loginPage = new HomePage(driver).goToLoginPage();
        loginPage.submitInvalidLogin("wrong@test.com", "12345");

        Assert.assertEquals(loginPage.getErrorMessage(),
                "Your email or password is incorrect!",
                "Error message for invalid login is not as expected");
    }

    @Test(groups = {"ui", "smoke"}, priority = 2)
    public void verifyLoginWithValidCredentials() {
        HomePage homePage = new HomePage(driver)
                .goToLoginPage()
                .loginAs(email, PASSWORD);

        Assert.assertTrue(homePage.getLoggedInText().contains("Adela"),
                "Logged in label is not displayed for email: " + email);
    }

    @Test(groups = {"ui", "regression"}, priority = 3)
    public void verifyLogoutReturnsToLoginPage() {
        LoginPage loginPage = new HomePage(driver)
                .goToLoginPage()
                .loginAs(email, PASSWORD)
                .logout();

        Assert.assertTrue(loginPage.getCurrentUrl().contains("/login"),
                "User was not redirected to login page after logout. URL: " + loginPage.getCurrentUrl());
    }
    @Test(groups={"ui","regression"}, priority =  4)
    public void verifySignupWithExistingEmailShowsError(){
        LoginPage loginPage =new HomePage(driver).goToLoginPage();
        loginPage.submitSignupExpectingError("Adela",email);

        Assert.assertEquals(loginPage.getSignupErrorMessage(),
                "Email Address already exist!",
                "Error message for existing email is not as expected. Email: " + email);
    }
}
