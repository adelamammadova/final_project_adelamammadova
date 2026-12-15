package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.AdHandler;
import utils.Config;

import java.time.Duration;

public class BasePage {
    protected final WebDriver driver;
    protected final WebDriverWait wait;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait=new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    protected void click(By locator){
        try{
            wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
        } catch (ElementClickInterceptedException e) {
            AdHandler.removeAds(driver);
            wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
        }
    }
    protected void type(By locator, String text){
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        element.clear();
        element.sendKeys(text);
    }

    protected String getText(By locator) {
        String text = wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).getText();
        return text.replace('\u00A0', ' ').trim();
    }

    protected void selectByValue(By locator, String value){
        Select select=new Select(wait.until(ExpectedConditions.visibilityOfElementLocated(locator)));
        select.selectByValue(value);
    }
    protected void selectByVisibleText(By locator, String text){
        Select select =new Select(wait.until(ExpectedConditions.visibilityOfElementLocated(locator)));
        select.selectByVisibleText(text);
    }
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
    protected void hover(By locator){
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        new Actions(driver).moveToElement(element).perform();
    }
    protected void openPage(String path) {
        driver.get(Config.BASE_URL + path);
        AdHandler.removeAds(driver);
    }
    protected String getDomAttribute(By locator, String attribute) {
        return wait.until(ExpectedConditions.presenceOfElementLocated(locator))
                .getDomAttribute(attribute);
    }
}
