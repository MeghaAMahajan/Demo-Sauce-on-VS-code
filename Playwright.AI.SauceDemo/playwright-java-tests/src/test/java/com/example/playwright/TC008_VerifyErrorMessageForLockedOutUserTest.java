package com.example.playwright;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class TC008_VerifyErrorMessageForLockedOutUserTest extends TestBase {
    private final String BASE = "https://www.saucedemo.com/";

    @Test
    public void lockedOutUserShowsLockedMessage() throws Exception {
        try {
            page.navigate(BASE);
            page.fill("#user-name", "locked_out_user");
            page.fill("#password", "secret_sauce");
            page.click("#login-button");
            String err = page.textContent("[data-test='error']");
            assertTrue(err != null && err.contains("Sorry, this user has been locked out"));
        } catch (Throwable t) {
            captureScreenshot("TC008_lockedOutUser");
            throw t;
        } finally {
            moveLatestVideo("TC008_lockedOutUser");
        }
    }
}
