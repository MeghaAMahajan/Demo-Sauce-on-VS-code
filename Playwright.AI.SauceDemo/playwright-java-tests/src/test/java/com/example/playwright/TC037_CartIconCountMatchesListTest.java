package com.example.playwright;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TC037_CartIconCountMatchesListTest extends TestBase {
    private final String BASE = "https://www.saucedemo.com/";

    @Test
    public void cartIconCountMatchesItemsListed() throws Exception {
        try {
            page.navigate(BASE);
            page.fill("#user-name", "standard_user");
            page.fill("#password", "secret_sauce");
            page.click("#login-button");

            page.locator("button.btn_inventory").nth(0).click();
            page.locator("button.btn_inventory").nth(1).click();
            page.locator("button.btn_inventory").nth(2).click();
            page.click(".shopping_cart_link");

            String badge = page.locator(".shopping_cart_badge").textContent().trim();
            // count items listed in cart
            int listed = page.locator(".cart_item").count();
            assertEquals(Integer.parseInt(badge), listed);
        } catch (Throwable t) {
            captureScreenshot("TC037_cartCountMatches");
            throw t;
        } finally {
            moveLatestVideo("TC037_cartCountMatches");
        }
    }
}
