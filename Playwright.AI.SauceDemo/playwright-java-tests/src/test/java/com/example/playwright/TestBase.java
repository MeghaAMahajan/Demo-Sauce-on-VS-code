package com.example.playwright;

import com.microsoft.playwright.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.RegisterExtension;
import org.junit.jupiter.api.extension.TestWatcher;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Comparator;
import java.util.Date;
import java.util.Optional;

public class TestBase {
    protected Playwright playwright;
    protected Browser browser;
    protected BrowserContext context;
    protected Page page;

    @RegisterExtension
    public TestWatcher testWatcher = new TestWatcher() {
        @Override
        public void testFailed(ExtensionContext context, Throwable cause) {
            String display = context.getDisplayName();
            String safe = sanitizeFileName(display);
            captureScreenshot(safe);
        }
    };

    @BeforeEach
    public void setup() {
        boolean headless = Boolean.parseBoolean(System.getProperty("headless", "true"));
        playwright = Playwright.create();
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(headless));

        Path videoDir = Paths.get("target/playwright-videos");
        try {
            Files.createDirectories(videoDir);
        } catch (IOException e) {
            // ignore
        }

        Browser.NewContextOptions options = new Browser.NewContextOptions()
            .setRecordVideoDir(videoDir);

        context = browser.newContext(options);
        page = context.newPage();
        page.setDefaultTimeout(10000);
    }

    protected void captureScreenshot(String name) {
        try {
            Path screenshots = Paths.get("target/playwright-screenshots");
            Files.createDirectories(screenshots);
            String ts = new SimpleDateFormat("yyyyMMdd-HHmmss").format(new Date());
            Path out = screenshots.resolve(name + "-" + ts + ".png");
            page.screenshot(new Page.ScreenshotOptions().setPath(out));
        } catch (Exception e) {
            System.err.println("Failed to capture screenshot: " + e.getMessage());
        }
    }

    private String sanitizeFileName(String input) {
        if (input == null) return "unknown";
        return input.replaceAll("[^a-zA-Z0-9-_\\.]+", "_");
    }

    protected void moveLatestVideo(String testName) {
        try {
            Path videoDir = Paths.get("target/playwright-videos");
            if (!Files.exists(videoDir)) return;
            Optional<Path> latest = Files.list(videoDir)
                    .filter(p -> !Files.isDirectory(p))
                    .max(Comparator.comparingLong(p -> p.toFile().lastModified()));
            if (latest.isPresent()) {
                Path src = latest.get();
                String ts = new SimpleDateFormat("yyyyMMdd-HHmmss").format(new Date());
                Path destDir = Paths.get("target/playwright-videos-archived");
                Files.createDirectories(destDir);
                Path dest = destDir.resolve(testName + "-" + ts + ".webm");
                Files.move(src, dest);
            }
        } catch (Exception e) {
            System.err.println("Failed to move video: " + e.getMessage());
        }
    }

    @AfterEach
    public void tearDown() {
        try {
            if (context != null) context.close();
            if (browser != null) browser.close();
            if (playwright != null) playwright.close();
        } catch (Exception e) {
            // ignore
        }
    }
}
