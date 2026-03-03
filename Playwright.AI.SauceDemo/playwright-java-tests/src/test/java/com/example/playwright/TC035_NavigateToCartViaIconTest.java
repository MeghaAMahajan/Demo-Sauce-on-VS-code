package com.example.playwright;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class TC035_NavigateToCartViaIconTest extends TestBase {
    private final String BASE = "https://www.saucedemo.com/";

    @Test
    public void clickingCartIconGoesToCartPage() throws Exception {
        try {
            page.navigate(BASE);
            page.fill("#user-name", "standard_user");
            page.fill("#password", "secret_sauce");
            page.click("#login-button");

            page.locator("button.btn_inventory").first().click();
            page.click(".shopping_cart_link");
            assertTrue(page.url().contains("/cart.html"));
        } catch (Throwable t) {
            captureScreenshot("TC035_navigateToCart");
            throw t;
        } finally {
            moveLatestVideo("TC035_navigateToCart");
        }
    }
}
