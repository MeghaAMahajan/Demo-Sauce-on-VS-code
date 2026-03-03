package com.example.playwright;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class TC049_ErrorFirstNameRequiredTest extends TestBase {
    private final String BASE = "https://www.saucedemo.com/";

    @Test
    public void errorShownWhenFirstNameEmpty() throws Exception {
        try {
            page.navigate(BASE);
            page.fill("#user-name", "standard_user");
            page.fill("#password", "secret_sauce");
            page.click("#login-button");
            page.locator("button.btn_inventory").first().click();
            page.click(".shopping_cart_link");
            page.click("#checkout");

            // leave first name empty
            page.fill("#last-name", "Doe");
            page.fill("#postal-code", "90210");
            page.click("#continue");

            assertTrue(page.isVisible("h3[data-test='error']") || page.textContent("body").contains("First Name is required") );
        } catch (Throwable t) {
            captureScreenshot("TC049_firstNameError");
            throw t;
        } finally {
            moveLatestVideo("TC049_firstNameError");
        }
    }
}
