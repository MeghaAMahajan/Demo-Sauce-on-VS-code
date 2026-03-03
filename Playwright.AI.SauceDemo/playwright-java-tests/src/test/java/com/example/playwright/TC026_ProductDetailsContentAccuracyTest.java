package com.example.playwright;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class TC026_ProductDetailsContentAccuracyTest extends TestBase {
    @Test
    public void productDetailShowsCorrectContent() throws Exception {
        try {
            page.navigate("https://www.saucedemo.com/");
            page.fill("#user-name", "standard_user");
            page.fill("#password", "secret_sauce");
            page.click("#login-button");

            // Click Sauce Labs Backpack (expected to exist)
            page.locator("text=Sauce Labs Backpack").first().click();
            String title = page.textContent(".inventory_details_name");
            String price = page.textContent(".inventory_details_price");
            String desc = page.textContent(".inventory_details_desc");

            assertEquals("Sauce Labs Backpack", title);
            assertTrue(price != null && price.contains("29.99"));
            assertTrue(desc != null && !desc.isEmpty());
        } catch (Throwable t) {
            captureScreenshot("TC026_productDetailsAccuracy");
            throw t;
        } finally {
            moveLatestVideo("TC026_productDetailsAccuracy");
        }
    }
}
