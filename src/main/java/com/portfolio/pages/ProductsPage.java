package com.portfolio.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductsPage {
    private WebDriver driver;

    // 1. Locators (Sauce Labs Backpack mariyu Cart Icon)
    private By addToCartBackpack = By.id("add-to-cart-sauce-labs-backpack");
    private By cartIcon = By.className("shopping_cart_link");
    private By cartBadge = By.className("shopping_cart_badge");

    // 2. Constructor
    public ProductsPage(WebDriver driver) {
        this.driver = driver;
    }

    // 3. Action Methods
    public void addBackpackToCart() {
        driver.findElement(addToCartBackpack).click();
    }

    public void goToCart() {
        driver.findElement(cartIcon).click();
    }

    public String getCartItemCount() {
        return driver.findElement(cartBadge).getText();
    }
}