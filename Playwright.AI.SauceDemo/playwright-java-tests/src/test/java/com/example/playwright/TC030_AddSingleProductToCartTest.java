package com.example.playwright;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class TC030_AddSingleProductToCartTest extends TestBase {
    private final String BASE = "https://www.saucedemo.com/";

    @Test
    public void addSingleProductUpdatesCartIcon() throws Exception {
        try {
            page.navigate(BASE);
            page.fill("#user-name", "standard_user");
            page.fill("#password", "secret_sauce");
            page.click("#login-button");

            page.locator("button.btn_inventory").first().click();
            assertTrue(page.isVisible(".shopping_cart_badge"));
            assertTrue(page.locator(".shopping_cart_badge").textContent().trim().equals("1"));
        } catch (Throwable t) {
            captureScreenshot("TC030_addSingleProduct");
            throw t;
        } finally {
            moveLatestVideo("TC030_addSingleProduct");
        }
    }
}
