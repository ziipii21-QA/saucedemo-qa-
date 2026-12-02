package com.saucedemo.pages;

import com.saucedemo.models.Product;
import com.saucedemo.utils.PriceUtils;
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

    private final By pageTitle      = By.cssSelector("[data-test='title']");
    private final By inventoryList  = By.cssSelector("[data-test='inventory-list']");
    private final By sortDropdown   = By.cssSelector("[data-test='product-sort-container']");
    private final By inventoryItems = By.cssSelector("[data-test='inventory-item']");
    private final By itemName       = By.cssSelector("[data-test='inventory-item-name']");
    private final By itemPrices     = By.cssSelector("[data-test='inventory-item-price']");
    private final By cartLink       = By.cssSelector("[data-test='shopping-cart-link']");
    private final By cartBadge      = By.cssSelector("[data-test='shopping-cart-badge']");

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

    // ---------- מיון (משימה 3) ----------

    /** בחירת מיון לפי value: az, za, lohi, hilo. */
    public void sortBy(String value) {
        Select select = new Select(
                wait.until(ExpectedConditions.visibilityOfElementLocated(sortDropdown)));
        select.selectByValue(value);
    }

    /** הערך של המיון שנבחר כרגע. */
    public String getSelectedSortValue() {
        return new Select(driver.findElement(sortDropdown))
                .getFirstSelectedOption().getAttribute("value");
    }

    /** כל המחירים בעמוד לפי הסדר המוצג. לקרוא אחרי בחירת המיון. */
    public List<Double> getPrices() {
        List<WebElement> elements =
                wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(itemPrices));
        List<Double> prices = new ArrayList<>();
        for (WebElement element : elements) {
            prices.add(PriceUtils.parse(element.getText()).doubleValue());
        }
        return prices;
    }

    // ---------- מוצרים ועגלה (משימה 4) ----------

    /** קורא מהעמוד את כל המוצרים: שם + מחיר. */
    public List<Product> getProducts() {
        List<WebElement> items =
                wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(inventoryItems));
        List<Product> products = new ArrayList<>();
        for (WebElement item : items) {
            String name = item.findElement(itemName).getText();
            products.add(new Product(name, PriceUtils.parse(item.findElement(itemPrices).getText())));
        }
        return products;
    }

    /** לוחץ "Add to cart" על המוצר בשם הנתון. */
    public void addToCart(String productName) {
        for (WebElement item : driver.findElements(inventoryItems)) {
            if (item.findElement(itemName).getText().equals(productName)) {
                item.findElement(By.tagName("button")).click();
                return;
            }
        }
        throw new IllegalArgumentException("Product not found on page: " + productName);
    }

    /** המספר שמוצג על סמל העגלה. */
    public String getCartBadgeCount() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(cartBadge)).getText();
    }

    public void goToCart() {
        driver.findElement(cartLink).click();
    }
}