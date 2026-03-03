package com.example.playwright;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class TC010_VerifyErrorMessageForEmptyPasswordWithUsernameTest extends TestBase {
    private final String BASE = "https://www.saucedemo.com/";

    @Test
    public void emptyPasswordShowsPasswordRequired() throws Exception {
        try {
            page.navigate(BASE);
            page.fill("#user-name", "standard_user");
            page.click("#login-button");
            String err = page.textContent("[data-test='error']");
            assertTrue(err != null && err.contains("Password is required"));
        } catch (Throwable t) {
            captureScreenshot("TC010_emptyPassword");
            throw t;
        } finally {
            moveLatestVideo("TC010_emptyPassword");
        }
    }
}
