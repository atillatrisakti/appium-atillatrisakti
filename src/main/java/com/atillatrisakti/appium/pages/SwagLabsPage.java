package com.atillatrisakti.appium.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.atillatrisakti.appium.utils.Delay;

import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidBy;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class SwagLabsPage {

    private AppiumDriver driver;
    private WebDriverWait wait;

    public SwagLabsPage(AppiumDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    @AndroidFindBy(xpath = "//android.widget.EditText[@content-desc='test-Username']")
    WebElement usernameField;

    @AndroidFindBy(xpath = "//android.widget.EditText[@content-desc='test-Password']")
    WebElement passwordField;

    @AndroidFindBy(xpath = "//android.view.ViewGroup[@content-desc='test-LOGIN']")
    WebElement loginButton;

    @AndroidFindBy(xpath = "//android.view.ViewGroup[@content-desc='test-Modal Selector Button']/android.view.ViewGroup/android.view.ViewGroup/android.widget.ImageView")
    WebElement filterButton;
    
    @AndroidFindBy(xpath = "//android.widget.ScrollView[@content-desc='Selector container']/android.view.ViewGroup/android.view.ViewGroup[4]/android.view.ViewGroup")
    WebElement lowToHighFilterOption;


    public void performLogin(String username, String password) {
        wait.until(ExpectedConditions.visibilityOf(usernameField)).sendKeys(username);
        wait.until(ExpectedConditions.visibilityOf(passwordField)).sendKeys(password);
        wait.until(ExpectedConditions.elementToBeClickable(loginButton)).click();

        Delay.delay(2);
    }

    public void applyLowToHighFilter() {
        wait.until(ExpectedConditions.elementToBeClickable(filterButton)).click();
        wait.until(ExpectedConditions.elementToBeClickable(lowToHighFilterOption)).click();

        Delay.delay(2);
    }


    public boolean isLoginSuccessful() {
        String pageSource = driver.getPageSource();
        return pageSource.contains("PRODUCTS") || pageSource.contains("Sauce Labs") || pageSource.contains("ADD TO CART");
    }

    public boolean isLowToHighFilterApplied() {
        String pageSource = driver.getPageSource();
        int onesieIndex = pageSource.indexOf("Sauce Labs Onesie");
        int bikeIndex = pageSource.indexOf("Sauce Labs Bike Light");
        return onesieIndex != -1 && bikeIndex != -1 && onesieIndex < bikeIndex;
    }


    public boolean isErrorMessageDisplayed() {
        String pageSource = driver.getPageSource();
        return pageSource.contains("error") || 
               pageSource.contains("Error") ||
               pageSource.contains("do not match") ||
               pageSource.contains("invalid");
    }

    public String getPageSourceForDebug() {
        return driver.getPageSource();
    }
}
