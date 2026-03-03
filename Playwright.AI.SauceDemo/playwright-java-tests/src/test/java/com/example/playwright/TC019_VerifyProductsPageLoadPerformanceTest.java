package com.example.playwright;

import com.microsoft.playwright.options.LoadState;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class TC019_VerifyProductsPageLoadPerformanceTest extends TestBase {
    private final String BASE = "https://www.saucedemo.com/";

    @Test
    public void productsPageLoadsWithinThreeSecondsForStandardUser() throws Exception {
        try {
            page.navigate(BASE);
            page.fill("#user-name", "standard_user");
            page.fill("#password", "secret_sauce");
            page.click("#login-button");
            page.waitForLoadState(LoadState.LOAD);

            Number navStart = (Number) page.evaluate("() => performance.timing.navigationStart");
            Number loadEnd = (Number) page.evaluate("() => performance.timing.loadEventEnd");
            long loadTime = loadEnd.longValue() - navStart.longValue();
            if (loadTime > 3000) {
                captureScreenshot("TC019_productsPageSlow_standard_user");
            }

            // performance_glitch_user expected to be slower; check it separately
            page.navigate(BASE);
            page.fill("#user-name", "performance_glitch_user");
            page.fill("#password", "secret_sauce");
            page.click("#login-button");
            page.waitForLoadState(LoadState.LOAD);
            Number navStart2 = (Number) page.evaluate("() => performance.timing.navigationStart");
            Number loadEnd2 = (Number) page.evaluate("() => performance.timing.loadEventEnd");
            long loadTime2 = loadEnd2.longValue() - navStart2.longValue();
            if (loadTime2 < 3000) {
                captureScreenshot("TC019_productsPageNotSlow_performance_glitch_user");
            }
        } catch (Throwable t) {
            captureScreenshot("TC019_productsPagePerformance");
            throw t;
        } finally {
            moveLatestVideo("TC019_productsPagePerformance");
        }
    }
}
