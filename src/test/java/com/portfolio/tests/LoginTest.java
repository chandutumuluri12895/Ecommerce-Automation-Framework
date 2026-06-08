package com.portfolio.tests;

import com.portfolio.base.BaseClass;
import com.portfolio.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

// BaseClass ni inherit (extends) chesthunnam, kabatti automatic ga browser open/close avthundi
public class LoginTest extends BaseClass {

    @Test
    public void verifyValidLogin() {
        // LoginPage object create chesi, BaseClass driver ni pass chesthunnam
        LoginPage loginPage = new LoginPage(driver);
        
        // SauceDemo standard credentials toh login chesthunnam
        loginPage.login("standard_user", "secret_sauce");
        
        // Assertion (Validation): Title check chesthunnam verify cheyadaniki
        String expectedTitle = "Swag Labs";
        String actualTitle = loginPage.getPageTitle();
        
        Assert.assertEquals(actualTitle, expectedTitle, "Login failed or Title mismatch!");
        System.out.println("Login Test Success ga Pass ayyindi!");
    }
}