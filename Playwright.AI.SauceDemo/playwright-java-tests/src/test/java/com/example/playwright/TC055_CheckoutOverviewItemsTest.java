package com.example.playwright;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class TC055_CheckoutOverviewItemsTest extends TestBase {
    private final String BASE = "https://www.saucedemo.com/";

    @Test
    public void checkoutOverviewDisplaysCartItems() throws Exception {
        try {
            page.navigate(BASE);
            page.fill("#user-name", "standard_user");
            page.fill("#password", "secret_sauce");
            page.click("#login-button");
            page.locator("button.btn_inventory").first().click();
            page.locator("button.btn_inventory").nth(1).click();
            page.click(".shopping_cart_link");
            page.click("#checkout");
            page.fill("#first-name", "John");
            page.fill("#last-name", "Doe");
            page.fill("#postal-code", "90210");
            page.click("#continue");

            assertTrue(page.isVisible(".cart_item"));
            assertTrue(page.isVisible(".summary_subtotal_label") || page.isVisible(".summary_info"));
        } catch (Throwable t) {
            captureScreenshot("TC055_checkoutOverviewItems");
            throw t;
        } finally {
            moveLatestVideo("TC055_checkoutOverviewItems");
        }
    }
}
