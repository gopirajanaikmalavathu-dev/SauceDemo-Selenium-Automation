
package com.saucedemo.tests;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.saucedemo.base.BaseTest;
import com.saucedemo.pages.LoginPage;
import com.saucedemo.pages.InventoryPage;
import com.saucedemo.pages.CartPage;
import com.saucedemo.pages.CheckoutPage;

public class PurchaseTest extends BaseTest {

    @Test
    public void verifySuccessfulPurchase() throws IOException {

        // Login
        LoginPage loginPage = new LoginPage(driver, wait);
        loginPage.login("standard_user", "secret_sauce");

        // Add product to cart
        InventoryPage inventoryPage = new InventoryPage(driver, wait);
        inventoryPage.addFleeceJacketToCart();
        inventoryPage.clickShoppingCart();

        // Verify cart product
        CartPage cartPage = new CartPage(driver, wait);

        Assert.assertEquals(
            cartPage.getProductName(),
            "Sauce Labs Fleece Jacket"
        );

        // Checkout
        cartPage.clickCheckout();

        CheckoutPage checkoutPage = new CheckoutPage(driver, wait);
        checkoutPage.enterCheckoutDetails("Raj", "Naik", "500001");
        checkoutPage.clickContinue();
        checkoutPage.clickFinish();

        // Verify confirmation
        Assert.assertEquals(
        	    checkoutPage.getConfirmationMessage(),
        	    "Thank you for your order!",
        	    "Order confirmation message is incorrect"
        	);
        takeScreenshot("Purchase_Success");
       
    }
}
