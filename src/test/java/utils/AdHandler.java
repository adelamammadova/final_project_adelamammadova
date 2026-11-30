package utils;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

public class AdHandler {

    private static final String REMOVE_ADS_SCRIPT =
            "document.querySelectorAll("
                    + "'ins.adsbygoogle, iframe[id^=\"aswift\"], iframe[id^=\"google_ads\"], .adsbygoogle'"
                    + ").forEach(el => el.remove());";

    public static void removeAds(WebDriver driver) {
        ((JavascriptExecutor) driver).executeScript(REMOVE_ADS_SCRIPT);
    }

    public static void closeVignetteIfPresent(WebDriver driver) {
        String url = driver.getCurrentUrl();
        if (url.contains("#google_vignette")) {
            driver.get(url.substring(0, url.indexOf("#google_vignette")));
            removeAds(driver);
        }
    }
}