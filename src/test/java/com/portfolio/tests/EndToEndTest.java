package com.portfolio.tests;

import com.portfolio.base.BaseClass;
import com.portfolio.pages.CheckoutPage;
import com.portfolio.pages.LoginPage;
import com.portfolio.pages.ProductsPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class EndToEndTest extends BaseClass {

    @Test
    public void verifyOrderPlacement() {
        // Step 1: Login
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");

        // Step 2: Add Product & Go to Cart
        ProductsPage productsPage = new ProductsPage(driver);
        productsPage.addBackpackToCart();
        productsPage.goToCart();

        // Step 3: Checkout Process
        CheckoutPage checkoutPage = new CheckoutPage(driver);
        checkoutPage.clickCheckout();
        checkoutPage.enterShippingDetails("Pavan", "Chandra", "534001");
        checkoutPage.clickFinish();

        // Step 4: Final Validation
        String confirmation = checkoutPage.getOrderConfirmationMessage();
        Assert.assertEquals(confirmation, "Thank you for your order!", "Order placement failed!");
        
        System.out.println("End-to-End Test Pass! Order successfully placed.");
    }
}