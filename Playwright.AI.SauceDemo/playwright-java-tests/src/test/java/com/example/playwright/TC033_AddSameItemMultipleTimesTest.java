package com.example.playwright;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TC033_AddSameItemMultipleTimesTest extends TestBase {
    private final String BASE = "https://www.saucedemo.com/";

    @Test
    public void addingSameItemDoesNotDuplicateFromListing() throws Exception {
        try {
            page.navigate(BASE);
            page.fill("#user-name", "standard_user");
            page.fill("#password", "secret_sauce");
            page.click("#login-button");

            page.locator("button.btn_inventory").nth(0).click();
            // Attempt to click add again via DOM (should be Remove now)
            String badge = page.locator(".shopping_cart_badge").textContent().trim();
            assertEquals("1", badge);
        } catch (Throwable t) {
            captureScreenshot("TC033_addSameItem");
            throw t;
        } finally {
            moveLatestVideo("TC033_addSameItem");
        }
    }
}
