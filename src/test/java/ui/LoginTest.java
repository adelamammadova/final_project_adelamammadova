package ui;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;

public class LoginTest extends BaseTest {
    @Test(groups = {"ui", "smoke"}, priority =  1)
    public void verifyErrorOnInvalidLogin(){
        LoginPage loginPage=new HomePage(driver).goToLoginPage();
        loginPage.submitInvalidLogin("wrong@test.com","12345");

        Assert.assertEquals(loginPage.getErrorMessage(),
                "Your email or password is incorrect!",
                "Error message for invalid login is not as expected"
                );
    }

}
