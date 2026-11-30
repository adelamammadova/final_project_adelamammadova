package ui;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SetupCheckTest extends BaseTest {

    @Test
    public void verifyHomePageTitle() {
        Assert.assertTrue(driver.getTitle().contains("Automation Exercise"),
                "Home page title is wrong: " + driver.getTitle());
    }
}