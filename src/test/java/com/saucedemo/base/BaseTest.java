package com.saucedemo.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.util.HashMap;
import java.util.Map;

/**
 * מחלקת בסיס לכל בדיקות ה-UI.
 * פותחת דפדפן חדש לפני כל בדיקה וסוגרת אותו אחריה,
 * כך שכל בדיקה רצה בסביבה נקייה ובלתי תלויה.
 */
public abstract class BaseTest {

    protected static final String BASE_URL = "https://www.saucedemo.com";
    protected WebDriver driver;

    @BeforeMethod
    public void setUp() {
        ChromeOptions options = new ChromeOptions();

        // הרצה ב-Headless: mvn test -Dheadless=true
        boolean headless = Boolean.parseBoolean(System.getProperty("headless", "false"));
        if (headless) {
            options.addArguments("--headless=new");
            options.addArguments("--window-size=1920,1080");
        }

        // מבטל את חלונות מנהל הסיסמאות של Chrome ("הסיסמה נחשפה בדליפה"),
        // שעלולים לחסום לחיצות בהמשך התהליך
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        prefs.put("profile.password_manager_leak_detection", false);
        options.setExperimentalOption("prefs", prefs);

        // Selenium Manager (מובנה מגרסה 4.6) מוריד את ה-ChromeDriver המתאים אוטומטית
        driver = new ChromeDriver(options);
        if (!headless) {
            driver.manage().window().maximize();
        }
        driver.get(BASE_URL);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
