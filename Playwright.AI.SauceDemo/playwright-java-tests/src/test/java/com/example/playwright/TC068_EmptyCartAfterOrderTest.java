package com.example.playwright;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;

public class TC068_EmptyCartAfterOrderTest extends TestBase {
    private final String BASE = "https://www.saucedemo.com/";

    @Test
    public void cartEmptyAfterOrderAndBackHome() throws Exception {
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
            page.click("#finish");
            page.click("button:has-text('Back Home')");

            boolean badge = page.isVisible(".shopping_cart_badge");
            assertFalse(badge);
        } catch (Throwable t) {
            captureScreenshot("TC068_emptyCartAfterOrder");
            throw t;
        } finally {
            moveLatestVideo("TC068_emptyCartAfterOrder");
        }
    }
}
