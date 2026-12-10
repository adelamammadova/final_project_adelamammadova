package ui;

import base.BaseTest;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import pages.AccountCreatedPage;
import pages.HomePage;
import pages.SignupPage;
import utils.TestDataUtil;
import utils.UserApi;

public class RegisterTest extends BaseTest {

    private static final String NAME = "Adela";
    private static final String PASSWORD = "Test@12345";
    private String email;

    @Test(groups = {"ui", "smoke", "regression"}, priority = 1)
    public void verifyUserCanRegister() {
        email = TestDataUtil.generateUniqueEmail();

        SignupPage signupPage = new HomePage(driver)
                .goToLoginPage()
                .startSignup(NAME, email);

        AccountCreatedPage createdPage = signupPage
                .selectMrs()
                .enterPassword(PASSWORD)
                .selectBirthDate("10", "5", "1995")
                .subscribeToOffer()
                .fillName("Adela", "Tester")
                .fillAddress("Nizami street 1", "Canada", "Ontario",
                        "Toronto", "12345", "501234567")
                .clickCreateAccount();

        SoftAssert softAssert = new SoftAssert();
        softAssert.assertTrue(createdPage.getTitleText().equalsIgnoreCase("Account Created!"),
                "Account created message is not displayed for email: " + email);

        HomePage homePage = createdPage.clickContinue();
        softAssert.assertTrue(homePage.getLoggedInText().contains(NAME),
                "Logged in label does not contain user name: " + NAME);
        softAssert.assertAll();
    }

    @AfterMethod(alwaysRun = true)
    public void deleteCreatedAccount() {
        if (email != null) {
            UserApi.deleteAccount(email, PASSWORD);
        }
    }
}