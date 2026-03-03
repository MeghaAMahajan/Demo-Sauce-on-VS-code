package com.example.playwright;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class TC065_CheckoutCompleteLayoutResponsiveTest extends TestBase {
    private final String BASE = "https://www.saucedemo.com/";

    @Test
    public void completePageLayoutResponsive() throws Exception {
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

            page.setViewportSize(1920,1080);
            assertTrue(page.isVisible(".complete-header") || page.textContent("body").contains("THANK YOU FOR YOUR ORDER"));
            page.setViewportSize(768,1024);
            page.reload();
            assertTrue(page.isVisible(".complete-header") || page.textContent("body").contains("THANK YOU FOR YOUR ORDER"));
            page.setViewportSize(375,812);
            page.reload();
            assertTrue(page.isVisible(".complete-header") || page.textContent("body").contains("THANK YOU FOR YOUR ORDER"));
        } catch (Throwable t) {
            captureScreenshot("TC065_completeResponsive");
            throw t;
        } finally {
            moveLatestVideo("TC065_completeResponsive");
        }
    }
}
