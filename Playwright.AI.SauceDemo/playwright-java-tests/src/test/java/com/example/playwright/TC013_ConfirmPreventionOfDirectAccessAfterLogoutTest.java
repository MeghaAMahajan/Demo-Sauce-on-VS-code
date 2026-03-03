package com.example.playwright;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class TC013_ConfirmPreventionOfDirectAccessAfterLogoutTest extends TestBase {
    private final String BASE = "https://www.saucedemo.com/";

    @Test
    public void preventsDirectAccessToInventoryAfterLogout() throws Exception {
        try {
            page.navigate(BASE);
            page.fill("#user-name", "standard_user");
            page.fill("#password", "secret_sauce");
            page.click("#login-button");
            page.click("#react-burger-menu-btn");
            page.click("#logout_sidebar_link");
            page.navigate("https://www.saucedemo.com/inventory.html");
            assertTrue(page.url().equals(BASE));
        } catch (Throwable t) {
            captureScreenshot("TC013_directAccessAfterLogout");
            throw t;
        } finally {
            moveLatestVideo("TC013_directAccessAfterLogout");
        }
    }
}
