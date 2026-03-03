package com.example.playwright;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class TC048_CancelReturnsToCartTest extends TestBase {
    private final String BASE = "https://www.saucedemo.com/";

    @Test
    public void cancelNavigatesBackToCartWithoutLosingItems() throws Exception {
        try {
            page.navigate(BASE);
            page.fill("#user-name", "standard_user");
            page.fill("#password", "secret_sauce");
            page.click("#login-button");
            page.locator("button.btn_inventory").first().click();
            page.click(".shopping_cart_link");
            page.click("#checkout");
            page.click("button:has-text('Cancel')");

            assertTrue(page.url().contains("/cart.html"));
            assertTrue(page.isVisible(".cart_item"));
        } catch (Throwable t) {
            captureScreenshot("TC048_cancelToCart");
            throw t;
        } finally {
            moveLatestVideo("TC048_cancelToCart");
        }
    }
}
