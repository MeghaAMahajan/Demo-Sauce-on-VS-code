package com.example.playwright;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class TC004_VerifySuccessfulLoginTest extends TestBase {
    private final String BASE = "https://www.saucedemo.com/";

    @Test
    public void successfulLoginNavigatesToProducts() throws Exception {
        try {
            page.navigate(BASE);
            page.fill("#user-name", "standard_user");
            page.fill("#password", "secret_sauce");
            page.click("#login-button");
            assertTrue(page.url().contains("/inventory.html"));
            assertTrue(page.locator(".inventory_item").count() > 0);
        } catch (Throwable t) {
            captureScreenshot("TC004_successfulLogin");
            throw t;
        } finally {
            moveLatestVideo("TC004_successfulLogin");
        }
    }
}
