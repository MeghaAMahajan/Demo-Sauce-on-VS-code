package com.example.playwright;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class TC050_ErrorLastNameRequiredTest extends TestBase {
    private final String BASE = "https://www.saucedemo.com/";

    @Test
    public void errorShownWhenLastNameEmpty() throws Exception {
        try {
            page.navigate(BASE);
            page.fill("#user-name", "standard_user");
            page.fill("#password", "secret_sauce");
            page.click("#login-button");
            page.locator("button.btn_inventory").first().click();
            page.click(".shopping_cart_link");
            page.click("#checkout");

            page.fill("#first-name", "John");
            // leave last name empty
            page.fill("#postal-code", "90210");
            page.click("#continue");

            assertTrue(page.isVisible("h3[data-test='error']") || page.textContent("body").contains("Last Name is required") );
        } catch (Throwable t) {
            captureScreenshot("TC050_lastNameError");
            throw t;
        } finally {
            moveLatestVideo("TC050_lastNameError");
        }
    }
}
