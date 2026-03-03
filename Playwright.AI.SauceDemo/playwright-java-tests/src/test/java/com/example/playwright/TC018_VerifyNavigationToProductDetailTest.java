package com.example.playwright;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class TC018_VerifyNavigationToProductDetailTest extends TestBase {
    private final String BASE = "https://www.saucedemo.com/";

    @Test
    public void clickingProductImageOrNameNavigatesToDetail() throws Exception {
        try {
            page.navigate(BASE);
            page.fill("#user-name", "standard_user");
            page.fill("#password", "secret_sauce");
            page.click("#login-button");

            page.locator(".inventory_item_img").first().click();
            assertTrue(page.isVisible(".inventory_details_name"));
            page.click(".inventory_details_back_button");

            page.locator(".inventory_item_name").nth(1).click();
            assertTrue(page.isVisible(".inventory_details_name"));
        } catch (Throwable t) {
            captureScreenshot("TC018_productDetailNavigation");
            throw t;
        } finally {
            moveLatestVideo("TC018_productDetailNavigation");
        }
    }
}
