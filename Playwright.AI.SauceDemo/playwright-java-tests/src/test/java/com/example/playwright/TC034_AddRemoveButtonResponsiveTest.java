package com.example.playwright;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class TC034_AddRemoveButtonResponsiveTest extends TestBase {
    private final String BASE = "https://www.saucedemo.com/";

    @Test
    public void addRemoveButtonsResponsiveAcrossViewports() throws Exception {
        try {
            page.navigate(BASE);
            page.fill("#user-name", "standard_user");
            page.fill("#password", "secret_sauce");
            page.click("#login-button");

            page.setViewportSize(1920, 1080);
            assertTrue(page.isVisible("button.btn_inventory"));

            page.setViewportSize(768, 1024);
            page.reload();
            assertTrue(page.isVisible("button.btn_inventory"));

            page.setViewportSize(375, 812);
            page.reload();
            assertTrue(page.isVisible("button.btn_inventory"));
        } catch (Throwable t) {
            captureScreenshot("TC034_addRemoveResponsive");
            throw t;
        } finally {
            moveLatestVideo("TC034_addRemoveResponsive");
        }
    }
}
