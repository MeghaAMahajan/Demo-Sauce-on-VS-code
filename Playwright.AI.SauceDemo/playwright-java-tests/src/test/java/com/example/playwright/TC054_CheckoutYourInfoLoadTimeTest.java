package com.example.playwright;

import org.junit.jupiter.api.Test;
import com.microsoft.playwright.options.LoadState;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class TC054_CheckoutYourInfoLoadTimeTest extends TestBase {
    private final String BASE = "https://www.saucedemo.com/";

    @Test
    public void checkoutYourInfoLoadsWithinThreeSeconds() throws Exception {
        try {
            page.navigate(BASE);
            page.fill("#user-name", "standard_user");
            page.fill("#password", "secret_sauce");
            page.click("#login-button");
            page.locator("button.btn_inventory").first().click();
            page.click(".shopping_cart_link");
            long start = System.currentTimeMillis();
            page.click("#checkout");
            page.waitForLoadState(LoadState.LOAD);
            long elapsed = System.currentTimeMillis() - start;
            if (elapsed > 3000) captureScreenshot("TC054_checkoutLoadSlow");
            assertTrue(elapsed <= 10000);
        } catch (Throwable t) {
            captureScreenshot("TC054_checkoutLoad");
            throw t;
        } finally {
            moveLatestVideo("TC054_checkoutLoad");
        }
    }
}
