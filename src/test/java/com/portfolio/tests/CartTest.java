package com.portfolio.tests;

import com.portfolio.base.BaseClass;
import com.portfolio.pages.LoginPage;
import com.portfolio.pages.ProductsPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CartTest extends BaseClass {

    @Test
    public void verifyAddToCartFunctionality() {
        // Step 1: Login avvadam (Pata LoginPage object vaduthunnam)
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");

        // Step 2: Product ni cart lo veyadam
        ProductsPage productsPage = new ProductsPage(driver);
        productsPage.addBackpackToCart();

        // Step 3: Validation (Assertion) - Cart paina '1' ani number vachinda leda check cheyadam
        String itemCount = productsPage.getCartItemCount();
        Assert.assertEquals(itemCount, "1", "Product cart loki add avvaledu leda mismatch ayyindi!");

        System.out.println("Add to Cart validation Test Success ga Pass ayyindi!");
    }
}