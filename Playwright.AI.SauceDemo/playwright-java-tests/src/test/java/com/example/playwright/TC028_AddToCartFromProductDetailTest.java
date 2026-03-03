package com.example.playwright;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class TC028_AddToCartFromProductDetailTest extends TestBase {
    @Test
    public void addFromProductDetailUpdatesCartAndButton() throws Exception {
        try {
            page.navigate("https://www.saucedemo.com/");
            page.fill("#user-name", "standard_user");
            page.fill("#password", "secret_sauce");
            page.click("#login-button");

            page.locator("text=Sauce Labs Backpack").first().click();
            page.click("text=Add to cart");
            assertTrue(page.isVisible(".shopping_cart_badge"));
            assertTrue(page.textContent(".shopping_cart_badge").trim().equals("1"));
            String btn = page.textContent("button:has-text('Remove')");
            assertTrue(btn != null);
        } catch (Throwable t) {
            captureScreenshot("TC028_addFromDetail");
            throw t;
        } finally {
            moveLatestVideo("TC028_addFromDetail");
        }
    }
}
