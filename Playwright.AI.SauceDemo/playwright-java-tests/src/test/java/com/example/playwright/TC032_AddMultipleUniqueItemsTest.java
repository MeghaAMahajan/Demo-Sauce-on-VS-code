package com.example.playwright;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TC032_AddMultipleUniqueItemsTest extends TestBase {
    private final String BASE = "https://www.saucedemo.com/";

    @Test
    public void addMultipleUniqueItemsUpdatesCartCount() throws Exception {
        try {
            page.navigate(BASE);
            page.fill("#user-name", "standard_user");
            page.fill("#password", "secret_sauce");
            page.click("#login-button");

            page.locator("button.btn_inventory").nth(0).click();
            page.locator("button.btn_inventory").nth(2).click();
            page.locator("button.btn_inventory").nth(4).click();
            assertEquals("3", page.locator(".shopping_cart_badge").textContent().trim());
        } catch (Throwable t) {
            captureScreenshot("TC032_addMultipleUnique");
            throw t;
        } finally {
            moveLatestVideo("TC032_addMultipleUnique");
        }
    }
}
