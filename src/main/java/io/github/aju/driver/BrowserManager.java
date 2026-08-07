package io.github.aju.driver;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import io.github.aju.config.ConfigLoader;

/**
 * Manages browser lifecycle operations for AtlasQE.
 *
 * This class is responsible for creating browser instances,
 * browser contexts, and pages while applying framework
 * configuration consistently across test execution.
 */
public final class BrowserManager {

    private BrowserManager() {
        // Prevent instantiation
    }

    public static Browser launchBrowser() {

        Playwright playwright = PlaywrightFactory.getPlaywright();

        String browserName = ConfigLoader.get("browser");
        boolean headless = Boolean.parseBoolean(
                ConfigLoader.get("headless"));

        BrowserType.LaunchOptions options = new BrowserType.LaunchOptions()
                .setHeadless(headless);

        return switch (browserName.toLowerCase()) {

            case "firefox" ->
                playwright.firefox().launch(options);

            case "webkit" ->
                playwright.webkit().launch(options);

            default ->
                playwright.chromium().launch(options);
        };
    }

    /**
     * Creates a new isolated browser context.
     *
     * @param browser Active browser instance.
     * @return Newly created BrowserContext.
     */
    public static BrowserContext createContext(Browser browser) {
        return browser.newContext();
    }

    /**
     * Creates a new browser page within the provided context.
     *
     * @param browserContext Active browser context.
     * @return Newly created Page.
     */
    public static Page createPage(BrowserContext browserContext) {
        return browserContext.newPage();
    }
}