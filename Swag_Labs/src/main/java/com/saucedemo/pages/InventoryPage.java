
package com.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class InventoryPage {

    WebDriver driver;
    WebDriverWait wait;

    // Locator
    By fleeceJacket = By.id("add-to-cart-sauce-labs-fleece-jacket");
    By shoppingCart = By.className("shopping_cart_link");

    // Constructor
    public InventoryPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    // Actions
    public void addFleeceJacketToCart() {
    wait.until(ExpectedConditions.elementToBeClickable(fleeceJacket))
        .click();
    }

    public void clickShoppingCart() {
    wait.until(ExpectedConditions.elementToBeClickable(shoppingCart))
        .click();
    }

}
