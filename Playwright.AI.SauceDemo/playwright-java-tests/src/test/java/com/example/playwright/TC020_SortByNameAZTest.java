package com.example.playwright;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TC020_SortByNameAZTest extends TestBase {
    private final String BASE = "https://www.saucedemo.com/";

    @Test
    public void sortByNameAZ() throws Exception {
        try {
            page.navigate(BASE);
            page.fill("#user-name", "standard_user");
            page.fill("#password", "secret_sauce");
            page.click("#login-button");
            page.selectOption(".product_sort_container", "az");
            List<String> names = page.locator(".inventory_item_name").allTextContents();
            List<String> sorted = names.stream().sorted().collect(Collectors.toList());
            assertEquals(sorted, names);
        } catch (Throwable t) {
            captureScreenshot("TC020_sortByNameAZ");
            throw t;
        } finally {
            moveLatestVideo("TC020_sortByNameAZ");
        }
    }
}
