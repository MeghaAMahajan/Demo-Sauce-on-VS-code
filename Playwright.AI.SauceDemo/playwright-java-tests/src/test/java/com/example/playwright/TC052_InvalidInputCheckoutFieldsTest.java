package com.example.playwright;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class TC052_InvalidInputCheckoutFieldsTest extends TestBase {
    private final String BASE = "https://www.saucedemo.com/";

    @Test
    public void invalidCharactersAndLongValuesAcceptedOrHandled() throws Exception {
        try {
            page.navigate(BASE);
            page.fill("#user-name", "standard_user");
            page.fill("#password", "secret_sauce");
            page.click("#login-button");
            page.locator("button.btn_inventory").first().click();
            page.click(".shopping_cart_link");
            page.click("#checkout");

            page.fill("#first-name", "12345");
            page.fill("#last-name", "!@#$%^&*");
            page.fill("#postal-code", "90210902109021090210902109021090");
            page.click("#continue");

            // SauceDemo only validates non-empty; ensure navigation to next if non-empty
            assertTrue(page.url().contains("checkout-step-two.html"));
        } catch (Throwable t) {
            captureScreenshot("TC052_invalidInputCheckout");
            throw t;
        } finally {
            moveLatestVideo("TC052_invalidInputCheckout");
        }
    }
}
