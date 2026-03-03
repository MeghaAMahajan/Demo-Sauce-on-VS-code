package com.example.playwright;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class TC002_LoginPageLayoutResponsivenessTest extends TestBase {
    private final String BASE = "https://www.saucedemo.com/";

    @Test
    public void loginPageLayoutAdaptsAcrossViewports() throws Exception {
        try {
            // Desktop
            page.setViewportSize(1920, 1080);
            page.navigate(BASE);
            Boolean desktopOk = (Boolean) page.evaluate("() => document.documentElement.scrollWidth <= window.innerWidth");
            assertTrue(desktopOk);

            // Tablet
            page.setViewportSize(768, 1024);
            page.reload();
            Boolean tabletOk = (Boolean) page.evaluate("() => document.documentElement.scrollWidth <= window.innerWidth");
            assertTrue(tabletOk);

            // Mobile
            page.setViewportSize(375, 812);
            page.reload();
            Boolean mobileOk = (Boolean) page.evaluate("() => document.documentElement.scrollWidth <= window.innerWidth");
            assertTrue(mobileOk);

        } catch (Throwable t) {
            captureScreenshot("TC002_loginLayoutResponsive");
            throw t;
        } finally {
            moveLatestVideo("TC002_loginLayoutResponsive");
        }
    }
}
