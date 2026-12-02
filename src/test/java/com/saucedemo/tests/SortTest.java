package com.saucedemo.tests;

import com.saucedemo.base.BaseTest;
import com.saucedemo.pages.InventoryPage;
import com.saucedemo.pages.LoginPage;
import com.saucedemo.utils.SortUtils;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.List;

public class SortTest extends BaseTest {

    private InventoryPage inventory;

    // רץ אחרי ה-BeforeMethod של BaseTest (הדפדפן כבר פתוח)
    @BeforeMethod
    public void loginAsStandardUser() {
        new LoginPage(driver).login("standard_user", "secret_sauce");
        inventory = new InventoryPage(driver);
        Assert.assertTrue(inventory.isLoaded(), "עמוד המוצרים לא נטען");
    }

    @Test(description = "מיון מחיר מהנמוך לגבוה (lohi) מציג מחירים בסדר עולה")
    public void sortByPriceLowToHigh() {
        inventory.sortBy("lohi");
        Assert.assertEquals(inventory.getSelectedSortValue(), "lohi");

        List<Double> prices = inventory.getPrices();
        Assert.assertFalse(prices.isEmpty(), "לא נמצאו מחירים בעמוד");
        Assert.assertTrue(SortUtils.isSorted(prices, true),
                "המחירים אינם בסדר עולה: " + prices);
    }

    @Test(description = "מיון מחיר מהגבוה לנמוך (hilo) מציג מחירים בסדר יורד")
    public void sortByPriceHighToLow() {
        inventory.sortBy("hilo");
        Assert.assertEquals(inventory.getSelectedSortValue(), "hilo");

        List<Double> prices = inventory.getPrices();
        Assert.assertFalse(prices.isEmpty(), "לא נמצאו מחירים בעמוד");
        Assert.assertTrue(SortUtils.isSorted(prices, false),
                "המחירים אינם בסדר יורד: " + prices);
    }
}