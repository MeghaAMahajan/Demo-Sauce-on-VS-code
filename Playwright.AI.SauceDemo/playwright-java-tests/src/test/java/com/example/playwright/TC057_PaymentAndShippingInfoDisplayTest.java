package com.example.playwright;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class TC057_PaymentAndShippingInfoDisplayTest extends TestBase {
    private final String BASE = "https://www.saucedemo.com/";

    @Test
    public void paymentAndShippingInfoVisible() throws Exception {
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

            assertTrue(page.textContent(".summary_info").contains("SauceCard") || page.textContent("body").contains("SauceCard"));
            assertTrue(page.textContent(".summary_info").contains("Pony") || page.textContent("body").contains("Pony"));
        } catch (Throwable t) {
            captureScreenshot("TC057_paymentShippingInfo");
            throw t;
        } finally {
            moveLatestVideo("TC057_paymentShippingInfo");
        }
    }
}
