package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.safari.SafariDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import utils.AdHandler;
import utils.Config;

import java.time.Duration;

public class BaseTest {

    protected WebDriver driver;
    protected WebDriverWait wait;


    @Parameters("browser")
    @BeforeMethod(alwaysRun = true)
    public void setUp(@Optional("chrome") String browser) {
        driver = createDriver(browser);
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.get(Config.BASE_URL);
        AdHandler.removeAds(driver);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    private WebDriver createDriver(String browser) {
        switch (browser.toLowerCase()) {
            case "chrome":
                ChromeOptions options = new ChromeOptions();
                options.addArguments("--host-resolver-rules="
                        + "MAP *.doubleclick.net 127.0.0.1,"
                        + "MAP *.googlesyndication.com 127.0.0.1,"
                        + "MAP *.googleadservices.com 127.0.0.1,"
                        + "MAP *.googletagservices.com 127.0.0.1,"
                        + "MAP adservice.google.com 127.0.0.1");
                return new ChromeDriver(options);
            case "safari":
                return new SafariDriver();
            default:
                throw new IllegalArgumentException(
                        "Unsupported browser: " + browser + ". Use chrome or safari");
        }
    }
}
