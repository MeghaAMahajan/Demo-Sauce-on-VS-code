package com.example.playwright;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class TC038_CartPageResponsiveTest extends TestBase {
    private final String BASE = "https://www.saucedemo.com/";

    @Test
    public void cartPageResponsiveAcrossViewports() throws Exception {
        try {
            page.navigate(BASE);
            page.fill("#user-name", "standard_user");
            page.fill("#password", "secret_sauce");
            page.click("#login-button");
            page.locator("button.btn_inventory").first().click();
            page.click(".shopping_cart_link");

            page.setViewportSize(1920, 1080);
            boolean desktopOk = (Boolean) page.evaluate("() => document.documentElement.scrollWidth <= window.innerWidth");
            assertTrue(desktopOk);

            page.setViewportSize(768, 1024);
            page.reload();
            boolean tabletOk = (Boolean) page.evaluate("() => document.documentElement.scrollWidth <= window.innerWidth");
            assertTrue(tabletOk);

            page.setViewportSize(375, 812);
            page.reload();
            boolean mobileOk = (Boolean) page.evaluate("() => document.documentElement.scrollWidth <= window.innerWidth");
            assertTrue(mobileOk);
        } catch (Throwable t) {
            captureScreenshot("TC038_cartResponsive");
            throw t;
        } finally {
            moveLatestVideo("TC038_cartResponsive");
        }
    }
}
