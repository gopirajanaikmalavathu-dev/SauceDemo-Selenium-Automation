
package com.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CheckoutPage {

    WebDriver driver;
    WebDriverWait wait;

    // Locators
    By firstName = By.id("first-name");
    By lastName = By.id("last-name");
    By postalCode = By.id("postal-code");
    By continueButton = By.id("continue");
    By finishButton = By.id("finish");
    By confirmationMessage = By.cssSelector(".complete-header");

    // Constructor
    public CheckoutPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    // Actions

public void enterCheckoutDetails(String first, String last, String postal) {

    wait.until(ExpectedConditions.visibilityOfElementLocated(firstName))
        .sendKeys(first);

    wait.until(ExpectedConditions.visibilityOfElementLocated(lastName))
        .sendKeys(last);

    wait.until(ExpectedConditions.visibilityOfElementLocated(postalCode))
        .sendKeys(postal);
}

public void clickContinue() {
    wait.until(ExpectedConditions.elementToBeClickable(continueButton))
        .click();
}

public void clickFinish() {
    wait.until(ExpectedConditions.elementToBeClickable(finishButton))
        .click();
}

public String getConfirmationMessage() {
    return wait.until(ExpectedConditions.visibilityOfElementLocated(confirmationMessage))
               .getText();
}

}
