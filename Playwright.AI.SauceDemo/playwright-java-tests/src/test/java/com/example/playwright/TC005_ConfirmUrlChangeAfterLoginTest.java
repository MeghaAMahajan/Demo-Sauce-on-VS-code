package com.example.playwright;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class TC005_ConfirmUrlChangeAfterLoginTest extends TestBase {
    private final String BASE = "https://www.saucedemo.com/";

    @Test
    public void urlChangesToInventoryAfterLogin() throws Exception {
        try {
            page.navigate(BASE);
            page.fill("#user-name", "standard_user");
            page.fill("#password", "secret_sauce");
            page.click("#login-button");
            assertTrue(page.url().contains("/inventory.html"));
            assertEquals("https://www.saucedemo.com/inventory.html", page.url());
        } catch (Throwable t) {
            captureScreenshot("TC005_confirmUrlChange");
            throw t;
        } finally {
            moveLatestVideo("TC005_confirmUrlChange");
        }
    }
}
