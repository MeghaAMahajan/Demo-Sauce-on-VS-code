package com.example.playwright;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class TC046_CheckoutYourInformationElementsTest extends TestBase {
    private final String BASE = "https://www.saucedemo.com/";

    @Test
    public void checkoutYourInfoFieldsVisibleAndInteractable() throws Exception {
        try {
            page.navigate(BASE);
            page.fill("#user-name", "standard_user");
            page.fill("#password", "secret_sauce");
            page.click("#login-button");
            page.locator("button.btn_inventory").first().click();
            page.click(".shopping_cart_link");
            page.click("#checkout");

            assertTrue(page.isVisible("#first-name"));
            assertTrue(page.isVisible("#last-name"));
            assertTrue(page.isVisible("#postal-code"));
        } catch (Throwable t) {
            captureScreenshot("TC046_checkoutFields");
            throw t;
        } finally {
            moveLatestVideo("TC046_checkoutFields");
        }
    }
}
