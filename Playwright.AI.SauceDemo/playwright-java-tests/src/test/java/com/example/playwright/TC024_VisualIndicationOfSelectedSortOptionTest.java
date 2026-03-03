package com.example.playwright;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class TC024_VisualIndicationOfSelectedSortOptionTest extends TestBase {
    @Test
    public void selectedSortOptionIsVisiblySelected() throws Exception {
        try {
            page.navigate("https://www.saucedemo.com/");
            page.fill("#user-name", "standard_user");
            page.fill("#password", "secret_sauce");
            page.click("#login-button");

            page.selectOption(".product_sort_container", "az");
            String val = page.inputValue(".product_sort_container");
            assertTrue(val.equals("az"));

            page.selectOption(".product_sort_container", "hilo");
            String val2 = page.inputValue(".product_sort_container");
            assertTrue(val2.equals("hilo"));
        } catch (Throwable t) {
            captureScreenshot("TC024_selectedSortVisual");
            throw t;
        } finally {
            moveLatestVideo("TC024_selectedSortVisual");
        }
    }
}
