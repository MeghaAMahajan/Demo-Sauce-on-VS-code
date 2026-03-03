package com.example.playwright;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TC041_CartIconUpdateAfterRemovalTest extends TestBase {
    private final String BASE = "https://www.saucedemo.com/";

    @Test
    public void cartIconUpdatesWhenItemRemoved() throws Exception {
        try {
            page.navigate(BASE);
            page.fill("#user-name", "standard_user");
            page.fill("#password", "secret_sauce");
            page.click("#login-button");

            page.locator("button.btn_inventory").nth(0).click();
            page.locator("button.btn_inventory").nth(2).click();
            page.click(".shopping_cart_link");

            page.locator("button:has-text('Remove')").first().click();
            String badge = page.isVisible(".shopping_cart_badge") ? page.locator(".shopping_cart_badge").textContent().trim() : "0";
            assertEquals("1", badge);
        } catch (Throwable t) {
            captureScreenshot("TC041_cartIconAfterRemove");
            throw t;
        } finally {
            moveLatestVideo("TC041_cartIconAfterRemove");
        }
    }
}
