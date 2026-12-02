package com.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object לעמוד המוצרים (העמוד שאחרי התחברות מוצלחת).
 * במשימות 3 ו-4 נרחיב אותו: מיון, קריאת מחירים, הוספה לעגלה.
 */
public class InventoryPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By pageTitle     = By.cssSelector("[data-test='title']");
    private final By inventoryList = By.cssSelector("[data-test='inventory-list']");

    public InventoryPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /** האם עמוד המוצרים נטען (רשימת המוצרים מוצגת). */
    public boolean isLoaded() {
        try {
            wait.until(ExpectedConditions.urlContains("inventory.html"));
            return driver.findElement(inventoryList).isDisplayed();
        } catch (org.openqa.selenium.TimeoutException e) {
            return false;
        }
    }

    public String getTitle() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(pageTitle)).getText();
    }
}
