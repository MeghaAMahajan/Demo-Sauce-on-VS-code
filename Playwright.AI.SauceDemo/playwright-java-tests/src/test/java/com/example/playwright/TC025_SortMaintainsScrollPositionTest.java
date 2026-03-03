package com.example.playwright;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class TC025_SortMaintainsScrollPositionTest extends TestBase {
    @Test
    public void sortKeepsUserScrollPosition() throws Exception {
        try {
            page.navigate("https://www.saucedemo.com/");
            page.fill("#user-name", "standard_user");
            page.fill("#password", "secret_sauce");
            page.click("#login-button");

            page.evaluate("() => window.scrollTo(0, 400)");
            Number before = (Number) page.evaluate("() => window.scrollY");
            page.selectOption(".product_sort_container", "az");
            Number after = (Number) page.evaluate("() => window.scrollY");
            // allow small variance
            assertTrue(Math.abs(after.longValue() - before.longValue()) < 200);
        } catch (Throwable t) {
            captureScreenshot("TC025_sortMaintainsScroll");
            throw t;
        } finally {
            moveLatestVideo("TC025_sortMaintainsScroll");
        }
    }
}
