package com.atillatrisakti.appium.pages;

import java.time.Duration;

import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class CheckoutPage {
    private AppiumDriver driver;
    private WebDriverWait wait;

    public CheckoutPage(AppiumDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    @AndroidFindBy(xpath = "(//android.view.ViewGroup[@content-desc='test-ADD TO CART'])[1]")
    WebElement addToCartButton;

    @AndroidFindBy(xpath = "//android.view.ViewGroup[@content-desc='test-Cart']/android.view.ViewGroup/android.widget.ImageView")
    WebElement cartIcon;

    @AndroidFindBy(xpath = "//android.view.ViewGroup[@content-desc='test-CHECKOUT']")
    WebElement checkoutButton;

    @AndroidFindBy(xpath = "//android.widget.EditText[@content-desc='test-First Name']")
    WebElement firstNameField;

    @AndroidFindBy(xpath = "//android.widget.EditText[@content-desc='test-Last Name']")
    WebElement lastNameField;

    @AndroidFindBy(xpath = "//android.widget.EditText[@content-desc='test-Zip/Postal Code']")
    WebElement zipCodeField;

    @AndroidFindBy(xpath = "//android.view.ViewGroup[@content-desc='test-CONTINUE']")
    WebElement continueButton;

    @AndroidFindBy(uiAutomator = "new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView(new UiSelector().text(\"FINISH\"))")
    private WebElement finishButton;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text, 'THANK YOU FOR YOUR ORDER') or contains(@text, 'CHECKOUT: COMPLETE!')]")
    WebElement successMessageText;
    
    
    public void checkout(String firstName, String lastName, String zipCode) {
        wait.until(ExpectedConditions.elementToBeClickable(addToCartButton)).click();
        wait.until(ExpectedConditions.elementToBeClickable(cartIcon)).click();
        wait.until(ExpectedConditions.elementToBeClickable(checkoutButton)).click();
        wait.until(ExpectedConditions.visibilityOf(firstNameField)).sendKeys(firstName);
        wait.until(ExpectedConditions.visibilityOf(lastNameField)).sendKeys(lastName);
        wait.until(ExpectedConditions.visibilityOf(zipCodeField)).sendKeys(zipCode);
        wait.until(ExpectedConditions.elementToBeClickable(continueButton)).click();
    }

    public void clickFinishButton() {
        wait.until(ExpectedConditions.elementToBeClickable(finishButton)).click();
    }

    public boolean isCheckoutSuccessful() {
        try {
            wait.until(ExpectedConditions.visibilityOf(successMessageText));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }
}
