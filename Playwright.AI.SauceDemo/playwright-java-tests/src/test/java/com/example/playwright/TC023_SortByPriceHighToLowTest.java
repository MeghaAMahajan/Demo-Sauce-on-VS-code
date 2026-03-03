package com.example.playwright;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TC023_SortByPriceHighToLowTest extends TestBase {
    private final String BASE = "https://www.saucedemo.com/";

    @Test
    public void sortByPriceHighToLow() throws Exception {
        try {
            page.navigate(BASE);
            page.fill("#user-name", "standard_user");
            page.fill("#password", "secret_sauce");
            page.click("#login-button");
            page.selectOption(".product_sort_container", "hilo");
            List<Double> prices = page.locator(".inventory_item_price").allTextContents()
                    .stream()
                    .map(s -> Double.parseDouble(s.replace("$","")))
                    .collect(Collectors.toList());
            List<Double> sorted = prices.stream().sorted((a,b)->b.compareTo(a)).collect(Collectors.toList());
            assertEquals(sorted, prices);
        } catch (Throwable t) {
            captureScreenshot("TC023_sortByPriceHighToLow");
            throw t;
        } finally {
            moveLatestVideo("TC023_sortByPriceHighToLow");
        }
    }
}
