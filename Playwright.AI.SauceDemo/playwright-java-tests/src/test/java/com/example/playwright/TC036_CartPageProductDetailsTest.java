package com.example.playwright;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class TC036_CartPageProductDetailsTest extends TestBase {
    private final String BASE = "https://www.saucedemo.com/";

    @Test
    public void cartPageDisplaysAddedProducts() throws Exception {
        try {
            page.navigate(BASE);
            page.fill("#user-name", "standard_user");
            page.fill("#password", "secret_sauce");
            page.click("#login-button");

            page.locator("button.btn_inventory").nth(0).click();
            page.locator("button.btn_inventory").nth(2).click();
            page.click(".shopping_cart_link");

            assertTrue(page.isVisible("text=Sauce Labs Backpack"));
            assertTrue(page.isVisible("text=Sauce Labs Bolt T-Shirt"));
        } catch (Throwable t) {
            captureScreenshot("TC036_cartContents");
            throw t;
        } finally {
            moveLatestVideo("TC036_cartContents");
        }
    }
}
