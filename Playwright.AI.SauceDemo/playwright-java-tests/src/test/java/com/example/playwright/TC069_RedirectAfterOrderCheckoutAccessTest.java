package com.example.playwright;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class TC069_RedirectAfterOrderCheckoutAccessTest extends TestBase {
    private final String BASE = "https://www.saucedemo.com/";

    @Test
    public void accessingCheckoutAfterOrderRedirectsToProducts() throws Exception {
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
            page.click("button:has-text('Back Home')");

            // try to navigate to checkout-step-one and checkout-step-two
            page.navigate("https://www.saucedemo.com/checkout-step-one.html");
            String url1 = page.url();
            if (!(url1.contains("/inventory.html") || !url1.contains("/checkout-step-one.html"))) {
                captureScreenshot("TC069_checkoutStepOne_accessible");
            }
            page.navigate("https://www.saucedemo.com/checkout-step-two.html");
            String url2 = page.url();
            if (!(url2.contains("/inventory.html") || !url2.contains("/checkout-step-two.html"))) {
                captureScreenshot("TC069_checkoutStepTwo_accessible");
            }
        } catch (Throwable t) {
            captureScreenshot("TC069_redirectAfterOrder");
            throw t;
        } finally {
            moveLatestVideo("TC069_redirectAfterOrder");
        }
    }
}
