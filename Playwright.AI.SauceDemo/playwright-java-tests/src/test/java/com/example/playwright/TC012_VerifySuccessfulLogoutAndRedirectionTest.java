package com.example.playwright;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class TC012_VerifySuccessfulLogoutAndRedirectionTest extends TestBase {
    private final String BASE = "https://www.saucedemo.com/";

    @Test
    public void logoutRedirectsToLogin() throws Exception {
        try {
            page.navigate(BASE);
            page.fill("#user-name", "standard_user");
            page.fill("#password", "secret_sauce");
            page.click("#login-button");
            page.click("#react-burger-menu-btn");
            page.click("#logout_sidebar_link");
            assertTrue(page.url().equals(BASE));
        } catch (Throwable t) {
            captureScreenshot("TC012_logoutRedirect");
            throw t;
        } finally {
            moveLatestVideo("TC012_logoutRedirect");
        }
    }
}
