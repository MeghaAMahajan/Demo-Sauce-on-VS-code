package com.example.playwright;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class TC009_VerifyErrorMessageForEmptyUsernamePasswordTest extends TestBase {
    private final String BASE = "https://www.saucedemo.com/";

    @Test
    public void emptyUsernameAndPasswordShowRequiredMessage() throws Exception {
        try {
            page.navigate(BASE);
            page.click("#login-button");
            String err = page.textContent("[data-test='error']");
            assertTrue(err != null && err.contains("Username is required"));
        } catch (Throwable t) {
            captureScreenshot("TC009_emptyUsernamePassword");
            throw t;
        } finally {
            moveLatestVideo("TC009_emptyUsernamePassword");
        }
    }
}
