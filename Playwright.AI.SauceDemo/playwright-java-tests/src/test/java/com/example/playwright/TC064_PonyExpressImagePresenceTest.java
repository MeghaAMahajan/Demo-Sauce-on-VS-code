package com.example.playwright;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class TC064_PonyExpressImagePresenceTest extends TestBase {
    private final String BASE = "https://www.saucedemo.com/";

    @Test
    public void ponyExpressImageDisplayedOnCompletePage() throws Exception {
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

            assertTrue(page.locator("img[alt*='pony']").count() > 0 || page.isVisible(".pony_express"));
        } catch (Throwable t) {
            captureScreenshot("TC064_ponyImage");
            throw t;
        } finally {
            moveLatestVideo("TC064_ponyImage");
        }
    }
}
