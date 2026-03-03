package com.example.playwright;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class TC051_ErrorPostalCodeRequiredTest extends TestBase {
    private final String BASE = "https://www.saucedemo.com/";

    @Test
    public void errorShownWhenPostalCodeEmpty() throws Exception {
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
            // leave postal code empty
            page.click("#continue");

            assertTrue(page.isVisible("h3[data-test='error']") || page.textContent("body").contains("Postal Code is required") );
        } catch (Throwable t) {
            captureScreenshot("TC051_postalCodeError");
            throw t;
        } finally {
            moveLatestVideo("TC051_postalCodeError");
        }
    }
}
