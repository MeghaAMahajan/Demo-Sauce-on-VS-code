package com.example.playwright;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class TC007_VerifyErrorMessageForValidUsernameIncorrectPasswordTest extends TestBase {
    private final String BASE = "https://www.saucedemo.com/";

    @Test
    public void validUsernameIncorrectPasswordShowsError() throws Exception {
        try {
            page.navigate(BASE);
            page.fill("#user-name", "standard_user");
            page.fill("#password", "incorrect_sauce");
            page.click("#login-button");
            String err = page.textContent("[data-test='error']");
            assertTrue(err != null && err.contains("Epic sadface"));
        } catch (Throwable t) {
            captureScreenshot("TC007_validUserIncorrectPassword");
            throw t;
        } finally {
            moveLatestVideo("TC007_validUserIncorrectPassword");
        }
    }
}
