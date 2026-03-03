package com.example.playwright;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class TC029_RemoveFromProductDetailTest extends TestBase {
    @Test
    public void removeFromProductDetailUpdatesCartAndButton() throws Exception {
        try {
            page.navigate("https://www.saucedemo.com/");
            page.fill("#user-name", "standard_user");
            page.fill("#password", "secret_sauce");
            page.click("#login-button");

            page.locator("text=Sauce Labs Bike Light").first().click();
            page.click("text=Add to cart");
            assertTrue(page.isVisible(".shopping_cart_badge"));
            page.click("text=Remove");
            boolean badgeVisible = page.locator(".shopping_cart_badge").count() > 0;
            assertTrue(!badgeVisible);
        } catch (Throwable t) {
            captureScreenshot("TC029_removeFromDetail");
            throw t;
        } finally {
            moveLatestVideo("TC029_removeFromDetail");
        }
    }
}
