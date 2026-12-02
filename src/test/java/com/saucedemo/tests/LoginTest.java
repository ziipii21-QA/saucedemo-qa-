package com.saucedemo.tests;

import com.saucedemo.base.BaseTest;
import com.saucedemo.pages.InventoryPage;
import com.saucedemo.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    private static final String STANDARD_USER = "standard_user";
    private static final String LOCKED_USER   = "locked_out_user";
    private static final String PASSWORD      = "secret_sauce";

    @Test(description = "התחברות תקינה עם משתמש רגיל מובילה לעמוד המוצרים")
    public void validLogin_navigatesToInventory() {
        new LoginPage(driver).login(STANDARD_USER, PASSWORD);

        InventoryPage inventory = new InventoryPage(driver);
        Assert.assertTrue(inventory.isLoaded(), "עמוד המוצרים לא נטען אחרי התחברות");
        Assert.assertEquals(inventory.getTitle(), "Products");
    }

    @Test(description = "סיסמה שגויה מציגה הודעת שגיאה ונשארים במסך ההתחברות")
    public void wrongPassword_showsError() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(STANDARD_USER, "wrong_password");

        Assert.assertEquals(loginPage.getErrorMessage(),
                "Epic sadface: Username and password do not match any user in this service");
        Assert.assertFalse(driver.getCurrentUrl().contains("inventory.html"),
                "המשתמש הועבר לעמוד המוצרים למרות סיסמה שגויה");
    }

    @Test(description = "משתמש חסום מקבל הודעת חסימה ואינו מתחבר")
    public void lockedOutUser_showsLockedError() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(LOCKED_USER, PASSWORD);

        Assert.assertEquals(loginPage.getErrorMessage(),
                "Epic sadface: Sorry, this user has been locked out.");
        Assert.assertFalse(driver.getCurrentUrl().contains("inventory.html"),
                "משתמש חסום הועבר לעמוד המוצרים");
    }
}
