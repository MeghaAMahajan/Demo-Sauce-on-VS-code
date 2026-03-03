package com.example.playwright;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class TC006_VerifyErrorMessageForInvalidLoginTest extends TestBase {
    private final String BASE = "https://www.saucedemo.com/";

    @Test
    public void invalidUsernamePasswordShowsCorrectError() throws Exception {
        try {
            page.navigate(BASE);
            page.fill("#user-name", "invalid_user");
            page.fill("#password", "wrong_password");
            page.click("#login-button");
            String err = page.textContent("[data-test='error']");
            assertTrue(err != null && err.contains("Epic sadface: Username and password do not match any user in this service"));
        } catch (Throwable t) {
            captureScreenshot("TC006_invalidLoginError");
            throw t;
        } finally {
            moveLatestVideo("TC006_invalidLoginError");
        }
    }
}
