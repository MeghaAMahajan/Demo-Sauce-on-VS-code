package com.example.playwright;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class TC027_BackToProductsButtonTest extends TestBase {
    @Test
    public void backToProductsNavigatesBack() throws Exception {
        try {
            page.navigate("https://www.saucedemo.com/");
            page.fill("#user-name", "standard_user");
            page.fill("#password", "secret_sauce");
            page.click("#login-button");

            page.locator(".inventory_item_name").first().click();
            assertTrue(page.isVisible(".inventory_details_name"));
            page.click(".inventory_details_back_button");
            assertTrue(page.url().contains("/inventory.html"));
        } catch (Throwable t) {
            captureScreenshot("TC027_backToProducts");
            throw t;
        } finally {
            moveLatestVideo("TC027_backToProducts");
        }
    }
}
