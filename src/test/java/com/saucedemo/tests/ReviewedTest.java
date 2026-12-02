package com.saucedemo.tests;

import com.saucedemo.base.BaseTest;
import com.saucedemo.utils.PriceUtils;
import com.saucedemo.utils.SortUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

/**
 * גרסה מתוקנת של OldTest (משימה 5).
 * המבנה נשמר קרוב למקור כדי שיהיה קל להשוות; פירוט הבעיות והתיקונים ב-CODE_REVIEW.md.
 */
public class ReviewedTest extends BaseTest { // תיקון 1: דפדפן נפתח/נסגר לכל בדיקה דרך BaseTest

    @Test(description = "אחרי מיון lohi כל המחירים בעמוד מסודרים בסדר עולה")
    public void sortByPriceLowToHigh_pricesAreAscending() { // תיקון 8: שם תיאורי, בלי throws Exception
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // תיקון 2: לוקטור יציב לפי id במקום XPath מוחלט
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("user-name")))
                .sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        // תיקון 3: המתנה מפורשת לתנאי במקום Thread.sleep(5000)
        wait.until(ExpectedConditions.urlContains("inventory.html"));

        // תיקון 4: קודם ממיינים, ורק אחר כך קוראים את המחירים
        new Select(wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.className("product_sort_container"))))
                .selectByValue("lohi");

        List<WebElement> priceElements = driver.findElements(By.className("inventory_item_price"));
        Assert.assertFalse(priceElements.isEmpty(), "לא נמצאו מחירים בעמוד");

        // תיקון 5: המרה למספרים במקום השוואת מחרוזות
        List<Double> prices = new ArrayList<>();
        for (WebElement element : priceElements) {
            prices.add(PriceUtils.parse(element.getText()).doubleValue());
        }

        // תיקון 6 + 7: בדיקת כל הרשימה, assert אמיתי, בלי try/catch שבולע שגיאות
        Assert.assertTrue(SortUtils.isSorted(prices, true),
                "המחירים אינם בסדר עולה: " + prices);
    }
}