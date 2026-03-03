package com.example.playwright;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class TC045_CartPersistenceBetweenPagesTest extends TestBase {
    private final String BASE = "https://www.saucedemo.com/";

    @Test
    public void cartPersistsWhenNavigatingBetweenCartAndProducts() throws Exception {
        try {
            page.navigate(BASE);
            page.fill("#user-name", "standard_user");
            page.fill("#password", "secret_sauce");
            page.click("#login-button");

            page.locator("button.btn_inventory").nth(0).click();
            assertTrue(page.locator(".shopping_cart_badge").textContent().trim().equals("1"));
            page.click(".shopping_cart_link");
            assertTrue(page.isVisible("text=Sauce Labs Backpack"));
            page.click("button:has-text('Continue Shopping')");
            assertTrue(page.locator(".shopping_cart_badge").textContent().trim().equals("1"));
            page.click(".shopping_cart_link");
            assertTrue(page.isVisible("text=Sauce Labs Backpack"));
        } catch (Throwable t) {
            captureScreenshot("TC045_cartPersistence");
            throw t;
        } finally {
            moveLatestVideo("TC045_cartPersistence");
        }
    }
}
