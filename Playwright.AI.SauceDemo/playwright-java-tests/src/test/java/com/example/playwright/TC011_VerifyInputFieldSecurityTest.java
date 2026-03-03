package com.example.playwright;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class TC011_VerifyInputFieldSecurityTest extends TestBase {
    private final String BASE = "https://www.saucedemo.com/";

    @Test
    public void inputFieldsResistInjectionAndXss() throws Exception {
        try {
            page.navigate(BASE);
            // SQL injection attempt
            page.fill("#user-name", "' OR '1'='1 --");
            page.fill("#password", "secret_sauce");
            page.click("#login-button");
            String err = page.textContent("[data-test='error']");
            assertTrue(err != null && err.contains("Epic sadface"));

            // XSS attempt
            page.fill("#user-name", "<script>alert('XSS')</script>");
            page.fill("#password", "secret_sauce");
            page.click("#login-button");
            String err2 = page.textContent("[data-test='error']");
            assertTrue(err2 != null && err2.contains("Epic sadface"));
        } catch (Throwable t) {
            captureScreenshot("TC011_inputFieldSecurity");
            throw t;
        } finally {
            moveLatestVideo("TC011_inputFieldSecurity");
        }
    }
}
