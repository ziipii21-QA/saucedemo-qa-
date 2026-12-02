package com.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

/**
 * Page Object לעמוד המוצרים.
 */
public class InventoryPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By pageTitle     = By.cssSelector("[data-test='title']");
    private final By inventoryList = By.cssSelector("[data-test='inventory-list']");
    private final By sortDropdown  = By.cssSelector("[data-test='product-sort-container']");
    private final By itemPrices    = By.cssSelector("[data-test='inventory-item-price']");

    public InventoryPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /** האם עמוד המוצרים נטען. */
    public boolean isLoaded() {
        try {
            wait.until(ExpectedConditions.urlContains("inventory.html"));
            return driver.findElement(inventoryList).isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }

    public String getTitle() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(pageTitle)).getText();
    }

    /**
     * בחירת מיון לפי value: az, za, lohi, hilo.
     */
    public void sortBy(String value) {
        Select select = new Select(
                wait.until(ExpectedConditions.visibilityOfElementLocated(sortDropdown)));
        select.selectByValue(value);
    }

    /** הערך של המיון שנבחר כרגע ב-dropdown. */
    public String getSelectedSortValue() {
        return new Select(driver.findElement(sortDropdown))
                .getFirstSelectedOption().getAttribute("value");
    }

    /**
     * קורא את כל המחירים בעמוד (לפי הסדר המוצג) וממיר ממחרוזת "$29.99" למספר.
     * חשוב: לקרוא אחרי בחירת המיון, כדי לקבל את הסדר העדכני.
     */
    public List<Double> getPrices() {
        List<WebElement> elements =
                wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(itemPrices));
        List<Double> prices = new ArrayList<>();
        for (WebElement element : elements) {
            String text = element.getText().replace("$", "").trim();
            prices.add(Double.parseDouble(text));
        }
        return prices;
    }
}