package com.example.playwright;

import com.microsoft.playwright.options.LoadState;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class TC003_LoginPageLoadPerformanceTest extends TestBase {
    private final String BASE = "https://www.saucedemo.com/";

    @Test
    public void loginPageLoadsWithinThreeSeconds() throws Exception {
        try {
            page.navigate(BASE);
            page.waitForLoadState(LoadState.LOAD);

            Number navStart = (Number) page.evaluate("() => performance.timing.navigationStart");
            Number loadEnd = (Number) page.evaluate("() => performance.timing.loadEventEnd");
            long loadTime = loadEnd.longValue() - navStart.longValue();

            assertTrue(loadTime <= 3000, "Load time was " + loadTime + "ms");
        } catch (Throwable t) {
            captureScreenshot("TC003_loginLoadPerformance");
            throw t;
        } finally {
            moveLatestVideo("TC003_loginLoadPerformance");
        }
    }
}
