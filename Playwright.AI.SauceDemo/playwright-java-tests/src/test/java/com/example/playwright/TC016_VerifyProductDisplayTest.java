package com.example.playwright;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class TC016_VerifyProductDisplayTest extends TestBase {
    private final String BASE = "https://www.saucedemo.com/";

    @Test
    public void productsShowImagesNamesAndPrices() throws Exception {
        try {
            page.navigate(BASE);
            page.fill("#user-name", "standard_user");
            page.fill("#password", "secret_sauce");
            page.click("#login-button");

            int count = page.locator(".inventory_item").count();
            assertTrue(count > 0);
            for (int i = 0; i < count; i++) {
                String name = page.locator(".inventory_item_name").nth(i).textContent();
                String price = page.locator(".inventory_item_price").nth(i).textContent();
                String img = page.locator(".inventory_item_img img").nth(i).getAttribute("src");
                assertTrue(name != null && !name.isEmpty());
                assertTrue(price != null && price.startsWith("$"));
                assertTrue(img != null && !img.isEmpty());
            }
        } catch (Throwable t) {
            captureScreenshot("TC016_productDisplay");
            throw t;
        } finally {
            moveLatestVideo("TC016_productDisplay");
        }
    }
}
