package com.example.playwright;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TC021_SortByNameZATest extends TestBase {
    private final String BASE = "https://www.saucedemo.com/";

    @Test
    public void sortByNameZA() throws Exception {
        try {
            page.navigate(BASE);
            page.fill("#user-name", "standard_user");
            page.fill("#password", "secret_sauce");
            page.click("#login-button");
            page.selectOption(".product_sort_container", "za");
            List<String> names = page.locator(".inventory_item_name").allTextContents();
            List<String> sorted = names.stream().sorted((a,b)->b.compareTo(a)).collect(Collectors.toList());
            assertEquals(sorted, names);
        } catch (Throwable t) {
            captureScreenshot("TC021_sortByNameZA");
            throw t;
        } finally {
            moveLatestVideo("TC021_sortByNameZA");
        }
    }
}
