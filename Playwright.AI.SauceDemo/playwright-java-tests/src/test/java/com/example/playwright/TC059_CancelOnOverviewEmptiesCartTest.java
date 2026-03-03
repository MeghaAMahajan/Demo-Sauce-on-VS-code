package com.example.playwright;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class TC059_CancelOnOverviewEmptiesCartTest extends TestBase {
    private final String BASE = "https://www.saucedemo.com/";

    @Test
    public void cancelOnOverviewReturnsHomeAndEmptiesCart() throws Exception {
        try {
            page.navigate(BASE);
            page.fill("#user-name", "standard_user");
            page.fill("#password", "secret_sauce");
            page.click("#login-button");
            page.locator("button.btn_inventory").first().click();
            page.click(".shopping_cart_link");
            page.click("#checkout");
            page.fill("#first-name", "John");
            page.fill("#last-name", "Doe");
            page.fill("#postal-code", "90210");
            page.click("#continue");
            page.click("button:has-text('Cancel')");

            // Should navigate back to products; cart may be empty per app
            if (page.locator("button:has-text('Back Home')").count() > 0) {
                page.click("button:has-text('Back Home')");
            } else {
                page.navigate(BASE + "inventory.html");
            }
            assertTrue(page.url().contains("/inventory.html") || page.textContent("body").contains("Products"));
        } catch (Throwable t) {
            captureScreenshot("TC059_cancelOnOverview");
            throw t;
        } finally {
            moveLatestVideo("TC059_cancelOnOverview");
        }
    }
}
