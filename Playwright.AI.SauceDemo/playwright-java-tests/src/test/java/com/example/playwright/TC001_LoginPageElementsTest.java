package com.example.playwright;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class TC001_LoginPageElementsTest extends TestBase {
    private final String BASE = "https://www.saucedemo.com/";

    @Test
    public void loginPageElementsDisplayAndAreInteractable() throws Exception {
        try {
            page.navigate(BASE);
            assertTrue(page.isVisible("#user-name"));
            assertTrue(page.isVisible("#password"));
            assertTrue(page.isVisible("#login-button"));

            // Interactability: can type into fields
            page.fill("#user-name", "temp_user");
            assertEquals("temp_user", page.inputValue("#user-name"));
            page.fill("#password", "p");
            assertEquals("p", page.inputValue("#password"));

            // Login button enabled
            assertTrue(page.locator("#login-button").isEnabled());
        } catch (Throwable t) {
            captureScreenshot("TC001_loginPageElements");
            throw t;
        } finally {
            moveLatestVideo("TC001_loginPageElements");
        }
    }
}
