package com.example.playwright;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class TC062_CheckoutCompleteNavigationTest extends TestBase {
    private final String BASE = "https://www.saucedemo.com/";

    @Test
    public void finishLeadsToCompletePage() throws Exception {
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
            page.click("#continue");
            page.click("#finish");

            assertTrue(page.url().contains("checkout-complete.html") || page.textContent("body").contains("THANK YOU FOR YOUR ORDER"));
        } catch (Throwable t) {
            captureScreenshot("TC062_completeNavigation");
            throw t;
        } finally {
            moveLatestVideo("TC062_completeNavigation");
        }
    }
}
