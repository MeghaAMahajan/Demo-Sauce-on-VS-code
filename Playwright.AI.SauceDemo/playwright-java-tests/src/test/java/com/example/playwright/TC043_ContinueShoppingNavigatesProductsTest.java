package com.example.playwright;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class TC043_ContinueShoppingNavigatesProductsTest extends TestBase {
    private final String BASE = "https://www.saucedemo.com/";

    @Test
    public void continueShoppingReturnsToProducts() throws Exception {
        try {
            page.navigate(BASE);
            page.fill("#user-name", "standard_user");
            page.fill("#password", "secret_sauce");
            page.click("#login-button");

            page.locator("button.btn_inventory").first().click();
            page.click(".shopping_cart_link");
            // Click continue shopping button
            page.click("button:has-text('Continue Shopping')");
            assertTrue(page.url().contains("/inventory.html"));
        } catch (Throwable t) {
            captureScreenshot("TC043_continueShopping");
            throw t;
        } finally {
            moveLatestVideo("TC043_continueShopping");
        }
    }
}
