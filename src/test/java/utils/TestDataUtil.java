package utils;

import org.testng.Reporter;

public class TestDataUtil {

    public static String generateUniqueEmail() {
        String email = "adela" + System.currentTimeMillis() + "@test.com";
        Reporter.log("Generated unique email: " + email, true);
        return email;
    }
}