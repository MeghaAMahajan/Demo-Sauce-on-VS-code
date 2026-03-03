package com.example.playwright;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class TC067_BackHomeNavigatesProductsTest extends TestBase {
    private final String BASE = "https://www.saucedemo.com/";

    @Test
    public void backHomeButtonGoesToProducts() throws Exception {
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

            assertTrue(page.url().contains("/inventory.html") || page.textContent("body").contains("Products"));
        } catch (Throwable t) {
            captureScreenshot("TC067_backHome");
            throw t;
        } finally {
            moveLatestVideo("TC067_backHome");
        }
    }
}
