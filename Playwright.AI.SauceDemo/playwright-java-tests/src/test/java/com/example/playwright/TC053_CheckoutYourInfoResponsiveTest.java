package com.example.playwright;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class TC053_CheckoutYourInfoResponsiveTest extends TestBase {
    private final String BASE = "https://www.saucedemo.com/";

    @Test
    public void checkoutYourInfoResponsiveAcrossViewports() throws Exception {
        try {
            page.navigate(BASE);
            page.fill("#user-name", "standard_user");
            page.fill("#password", "secret_sauce");
            page.click("#login-button");
            page.locator("button.btn_inventory").first().click();
            page.click(".shopping_cart_link");
            page.click("#checkout");

            page.setViewportSize(1920, 1080);
            assertTrue(page.isVisible("#first-name"));

            page.setViewportSize(768, 1024);
            page.reload();
            assertTrue(page.isVisible("#first-name"));

            page.setViewportSize(375, 812);
            page.reload();
            assertTrue(page.isVisible("#first-name"));
        } catch (Throwable t) {
            captureScreenshot("TC053_checkoutResponsive");
            throw t;
        } finally {
            moveLatestVideo("TC053_checkoutResponsive");
        }
    }
}
