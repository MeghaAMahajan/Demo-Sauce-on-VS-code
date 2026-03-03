package com.example.playwright;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;

public class TC040_RemoveItemFromCartPageTest extends TestBase {
    private final String BASE = "https://www.saucedemo.com/";

    @Test
    public void removeItemFromCartRemovesListing() throws Exception {
        try {
            page.navigate(BASE);
            page.fill("#user-name", "standard_user");
            page.fill("#password", "secret_sauce");
            page.click("#login-button");

            page.locator("button.btn_inventory").nth(0).click();
            page.locator("button.btn_inventory").nth(2).click();
            page.click(".shopping_cart_link");

            int before = page.locator(".cart_item").count();
            page.locator("button:has-text('Remove')").first().click();
            int after = page.locator(".cart_item").count();
            assertFalse(after >= before);
        } catch (Throwable t) {
            captureScreenshot("TC040_removeFromCart");
            throw t;
        } finally {
            moveLatestVideo("TC040_removeFromCart");
        }
    }
}
