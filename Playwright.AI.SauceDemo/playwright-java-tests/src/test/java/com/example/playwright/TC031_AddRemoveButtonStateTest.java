package com.example.playwright;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class TC031_AddRemoveButtonStateTest extends TestBase {
    private final String BASE = "https://www.saucedemo.com/";

    @Test
    public void addThenRemoveUpdatesCartAndButton() throws Exception {
        try {
            page.navigate(BASE);
            page.fill("#user-name", "standard_user");
            page.fill("#password", "secret_sauce");
            page.click("#login-button");

            page.locator("button.btn_inventory").nth(1).click();
            assertTrue(page.isVisible(".shopping_cart_badge"));
            assertTrue(page.locator(".shopping_cart_badge").textContent().trim().equals("1"));

            page.locator("button:has-text('Remove')").first().click();
            boolean badge = page.isVisible(".shopping_cart_badge");
            assertFalse(badge);
        } catch (Throwable t) {
            captureScreenshot("TC031_addThenRemove");
            throw t;
        } finally {
            moveLatestVideo("TC031_addThenRemove");
        }
    }
}
