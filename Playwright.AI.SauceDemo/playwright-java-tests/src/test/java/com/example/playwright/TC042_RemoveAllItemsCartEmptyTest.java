package com.example.playwright;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;

public class TC042_RemoveAllItemsCartEmptyTest extends TestBase {
    private final String BASE = "https://www.saucedemo.com/";

    @Test
    public void removingAllItemsResultsInEmptyCart() throws Exception {
        try {
            page.navigate(BASE);
            page.fill("#user-name", "standard_user");
            page.fill("#password", "secret_sauce");
            page.click("#login-button");

            page.locator("button.btn_inventory").nth(0).click();
            page.locator("button.btn_inventory").nth(2).click();
            page.click(".shopping_cart_link");

            // Remove all present remove buttons
            int removes = page.locator("button:has-text('Remove')").count();
            for (int i = 0; i < removes; i++) {
                page.locator("button:has-text('Remove')").first().click();
            }

            boolean badge = page.isVisible(".shopping_cart_badge");
            assertFalse(badge);
        } catch (Throwable t) {
            captureScreenshot("TC042_removeAllItems");
            throw t;
        } finally {
            moveLatestVideo("TC042_removeAllItems");
        }
    }
}
