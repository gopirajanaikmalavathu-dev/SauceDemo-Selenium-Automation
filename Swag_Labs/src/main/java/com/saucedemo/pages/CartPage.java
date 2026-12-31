
package com.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CartPage {

    WebDriver driver;
    WebDriverWait wait;

    // Locators
    By productName = By.className("inventory_item_name");
    By checkoutButton = By.id("checkout");

    // Constructor
    public CartPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    // Actions

public String getProductName() {
    return wait.until(ExpectedConditions.visibilityOfElementLocated(productName))
               .getText();
}

public void clickCheckout() {
    wait.until(ExpectedConditions.elementToBeClickable(checkoutButton))
        .click();
}

}
