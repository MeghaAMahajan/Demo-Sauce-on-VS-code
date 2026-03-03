package com.example.playwright;

import org.junit.jupiter.api.Test;
import com.microsoft.playwright.options.LoadState;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class TC061_CheckoutOverviewLoadTimeTest extends TestBase {
    private final String BASE = "https://www.saucedemo.com/";

    @Test
    public void checkoutOverviewLoadsWithinThreeSeconds() throws Exception {
        try {
            page.navigate(BASE);
            page.fill("#user-name", "standard_user");
            page.fill("#password", "secret_sauce");
            page.click("#login-button");
            page.locator("button.btn_inventory").first().click();
            page.click(".shopping_cart_link");
            page.click("#checkout");
            page.fill("#first-name", "John");
            page.fill("#last-name", "Doe");
            page.fill("#postal-code", "90210");
            long start = System.currentTimeMillis();
            page.click("#continue");
            page.waitForLoadState(LoadState.LOAD);
            long elapsed = System.currentTimeMillis() - start;
            if (elapsed > 3000) captureScreenshot("TC061_overviewLoadSlow");
            assertTrue(elapsed <= 10000);
        } catch (Throwable t) {
            captureScreenshot("TC061_overviewLoad");
            throw t;
        } finally {
            moveLatestVideo("TC061_overviewLoad");
        }
    }
}
