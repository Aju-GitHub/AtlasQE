package io.github.aju.driver;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Playwright;
import io.github.aju.config.ConfigLoader;

/**
 * Manages the browser lifecycle for AtlasQE.
 *
 * Responsible for launching configured browser instances
 * and managing browser-related execution settings.
 */
public final class BrowserManager {

    private BrowserManager() {
        // Prevent instantiation
    }

    public static Browser launchBrowser() {

        Playwright playwright = PlaywrightFactory.createPlaywright();

        String browserName = ConfigLoader.get("browser");
        boolean headless = Boolean.parseBoolean(
                ConfigLoader.get("headless"));

        BrowserType.LaunchOptions options =
                new BrowserType.LaunchOptions()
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
}