package com.saucedemo.tests;

import com.saucedemo.base.BaseTest;
import com.saucedemo.models.Product;
import com.saucedemo.pages.CartPage;
import com.saucedemo.pages.CheckoutPage;
import com.saucedemo.pages.InventoryPage;
import com.saucedemo.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;

public class PurchaseTest extends BaseTest {

    @Test(description = "רכישת המוצר הזול ביותר מקצה לקצה, כולל אימות Total = Item total + Tax")
    public void purchaseCheapestProduct_endToEnd() {
        // 1. התחברות
        new LoginPage(driver).login("standard_user", "secret_sauce");
        InventoryPage inventory = new InventoryPage(driver);
        Assert.assertTrue(inventory.isLoaded(), "עמוד המוצרים לא נטען");

        // 2. קריאת כל המוצרים מהעמוד ומציאת הזול ביותר (הקוד מחליט, לא אנחנו)
        List<Product> products = inventory.getProducts();
        Assert.assertFalse(products.isEmpty(), "לא נמצאו מוצרים בעמוד");

        Product cheapest = products.stream()
                .min(Comparator.comparing(Product::price))
                .orElseThrow();
        System.out.println("Cheapest product found: " + cheapest);

        // 3. הוספה לעגלה
        inventory.addToCart(cheapest.name());
        Assert.assertEquals(inventory.getCartBadgeCount(), "1", "מספר הפריטים בעגלה שגוי");

        // 4. עגלה → קופה
        inventory.goToCart();
        CartPage cart = new CartPage(driver);
        Assert.assertEquals(cart.getItemNames(), List.of(cheapest.name()),
                "העגלה לא מכילה בדיוק את המוצר הזול ביותר");
        cart.clickCheckout();

        CheckoutPage checkout = new CheckoutPage(driver);
        checkout.fillInformation("Test", "User", "12345");
        checkout.clickContinue();

        // 5. אימות סכומים במסך הסיכום (BigDecimal - בלי בעיות דיוק של double)
        Assert.assertEquals(checkout.getItemNames(), List.of(cheapest.name()));

        BigDecimal itemTotal = checkout.getItemTotal();
        BigDecimal tax = checkout.getTax();
        BigDecimal total = checkout.getTotal();

        Assert.assertEquals(itemTotal.compareTo(cheapest.price()), 0,
                "Item total (" + itemTotal + ") שונה ממחיר המוצר (" + cheapest.price() + ")");
        Assert.assertEquals(total.compareTo(itemTotal.add(tax)), 0,
                "Total (" + total + ") != Item total (" + itemTotal + ") + Tax (" + tax + ")");

        // 6. השלמת הרכישה
        checkout.clickFinish();
        Assert.assertEquals(checkout.getCompleteHeader(), "Thank you for your order!");
    }
}