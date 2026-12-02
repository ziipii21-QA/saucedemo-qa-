package com.saucedemo.pages;

import com.saucedemo.utils.PriceUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.math.BigDecimal;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

/**
 * Page Object לתהליך הקופה: פרטים → סיכום → סיום.
 */
public class CheckoutPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    // שלב 1: פרטי לקוח
    private final By firstNameField  = By.cssSelector("[data-test='firstName']");
    private final By lastNameField   = By.cssSelector("[data-test='lastName']");
    private final By postalCodeField = By.cssSelector("[data-test='postalCode']");
    private final By continueButton  = By.cssSelector("[data-test='continue']");

    // שלב 2: סיכום הזמנה
    private final By itemNames     = By.cssSelector("[data-test='inventory-item-name']");
    private final By subtotalLabel = By.cssSelector("[data-test='subtotal-label']");
    private final By taxLabel      = By.cssSelector("[data-test='tax-label']");
    private final By totalLabel    = By.cssSelector("[data-test='total-label']");
    private final By finishButton  = By.cssSelector("[data-test='finish']");

    // שלב 3: סיום
    private final By completeHeader = By.cssSelector("[data-test='complete-header']");

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // ---------- שלב 1 ----------

    public void fillInformation(String firstName, String lastName, String postalCode) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(firstNameField)).sendKeys(firstName);
        driver.findElement(lastNameField).sendKeys(lastName);
        driver.findElement(postalCodeField).sendKeys(postalCode);
    }

    public void clickContinue() {
        driver.findElement(continueButton).click();
    }

    // ---------- שלב 2 ----------

    public List<String> getItemNames() {
        wait.until(ExpectedConditions.urlContains("checkout-step-two.html"));
        List<String> names = new ArrayList<>();
        for (WebElement element : driver.findElements(itemNames)) {
            names.add(element.getText());
        }
        return names;
    }

    /** "Item total: $7.99" → 7.99 */
    public BigDecimal getItemTotal() {
        return PriceUtils.parse(readText(subtotalLabel));
    }

    /** "Tax: $0.64" → 0.64 */
    public BigDecimal getTax() {
        return PriceUtils.parse(readText(taxLabel));
    }

    /** "Total: $8.63" → 8.63 */
    public BigDecimal getTotal() {
        return PriceUtils.parse(readText(totalLabel));
    }

    public void clickFinish() {
        wait.until(ExpectedConditions.elementToBeClickable(finishButton)).click();
    }

    // ---------- שלב 3 ----------

    public String getCompleteHeader() {
        return readText(completeHeader);
    }

    private String readText(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).getText();
    }
}