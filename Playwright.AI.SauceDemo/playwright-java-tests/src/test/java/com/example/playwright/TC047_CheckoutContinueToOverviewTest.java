package com.example.playwright;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class TC047_CheckoutContinueToOverviewTest extends TestBase {
    private final String BASE = "https://www.saucedemo.com/";

    @Test
    public void providingValidInfoNavigatesToOverview() throws Exception {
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

            assertTrue(page.url().contains("checkout-step-two.html"));
        } catch (Throwable t) {
            captureScreenshot("TC047_checkoutToOverview");
            throw t;
        } finally {
            moveLatestVideo("TC047_checkoutToOverview");
        }
    }
}
