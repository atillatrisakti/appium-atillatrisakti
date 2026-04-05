package com.atillatrisakti.appium;


import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.Assert;

import com.atillatrisakti.appium.drivers.DriverSingleton;
import com.atillatrisakti.appium.pages.CheckoutPage;
import com.atillatrisakti.appium.pages.SwagLabsPage;

import io.appium.java_client.AppiumDriver;

public class SwagLabsTest {

    private AppiumDriver driver;
    private SwagLabsPage swagLabsPage;
    private CheckoutPage checkoutPage;

    @BeforeMethod
    public void setUp() {
        DriverSingleton.getInstance("android");
        driver = DriverSingleton.getDriver();
        swagLabsPage = new SwagLabsPage(driver);
        checkoutPage = new CheckoutPage(driver);
    }

    @AfterMethod
    public void tearDown() {
        DriverSingleton.closeObjectInstance();
    }

    @Test(priority = 1, description = "Perform login with valid credentials")
    public void testLogin() {
        swagLabsPage.performLogin("standard_user", "secret_sauce");
        Assert.assertTrue(swagLabsPage.isLoginSuccessful(), "Login failed, 'Products' not found in page source");
    }

    @Test(priority = 2, description = "Perform login with invalid credentials")
    public void testLoginWithInvalidCredentials() {
        swagLabsPage.performLogin("invalid_user", "invalid_password");
        Assert.assertTrue(swagLabsPage.isErrorMessageDisplayed(), "Expected error message not found in page source");
    }

    @Test(priority = 3, description = "Apply 'Price (low to high)' filter")
    public void testApplyLowToHighFilter() {
        swagLabsPage.performLogin("standard_user", "secret_sauce");
        Assert.assertTrue(swagLabsPage.isLoginSuccessful(), "Login failed, 'Products' not found in page source");
        swagLabsPage.applyLowToHighFilter();
        Assert.assertTrue(swagLabsPage.isLowToHighFilterApplied(), "Low to High filter not applied correctly");
    }

    @Test(priority = 4, description = "Add product to cart and proceed to checkout")
    public void testAddToCartAndCheckout() {
        swagLabsPage.performLogin("standard_user", "secret_sauce");
        Assert.assertTrue(swagLabsPage.isLoginSuccessful(), "Login failed, 'Products' not found in page source");
        checkoutPage.checkout("John", "Doe", "12345");
        checkoutPage.clickFinishButton();
        Assert.assertTrue(checkoutPage.isCheckoutSuccessful(), "Checkout process failed, 'THANK YOU FOR YOUR ORDER' not found in page source");
    }

    @Test(priority = 5, description = "Attempt checkout with missing information")
    public void testCheckoutWithMissingInformation() {
        swagLabsPage.performLogin("standard_user", "secret_sauce");
        Assert.assertTrue(swagLabsPage.isLoginSuccessful(), "Login failed, 'Products' not found in page source");
        checkoutPage.checkout("", "", "");
        Assert.assertFalse(checkoutPage.isCheckoutSuccessful(), "Expected failure not found in page source");
    }
}
