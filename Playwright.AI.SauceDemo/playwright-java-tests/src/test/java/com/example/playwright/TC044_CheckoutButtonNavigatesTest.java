package com.example.playwright;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class TC044_CheckoutButtonNavigatesTest extends TestBase {
    private final String BASE = "https://www.saucedemo.com/";

    @Test
    public void checkoutButtonGoesToCheckoutStepOne() throws Exception {
        try {
            page.navigate(BASE);
            page.fill("#user-name", "standard_user");
            page.fill("#password", "secret_sauce");
            page.click("#login-button");

            page.locator("button.btn_inventory").first().click();
            page.click(".shopping_cart_link");
            page.click("#checkout");
            assertTrue(page.url().contains("checkout-step-one.html"));
        } catch (Throwable t) {
            captureScreenshot("TC044_checkoutNavigates");
            throw t;
        } finally {
            moveLatestVideo("TC044_checkoutNavigates");
        }
    }
}
