package com.example.playwright;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class TC017_VerifyResponsiveProductGridTest extends TestBase {
    private final String BASE = "https://www.saucedemo.com/";

    @Test
    public void productGridAdaptsAcrossViewports() throws Exception {
        try {
            page.setViewportSize(1920, 1080);
            page.navigate(BASE);
            page.fill("#user-name", "standard_user");
            page.fill("#password", "secret_sauce");
            page.click("#login-button");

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
            captureScreenshot("TC017_productGridResponsive");
            throw t;
        } finally {
            moveLatestVideo("TC017_productGridResponsive");
        }
    }
}
