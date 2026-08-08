package io.github.aju.core;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.Page;
import io.github.aju.driver.BrowserManager;
import io.github.aju.driver.PlaywrightFactory;

/**
 * Base class for all AtlasQE UI tests.
 *
 * Provides the common Playwright resources required
 * by all UI automation tests.
 */
public abstract class BaseTest {

    protected Browser browser;

    protected BrowserContext browserContext;

    protected Page page;

    /**
     * Initializes the Playwright execution hierarchy.
     */
    protected void setUp() {

        browser = BrowserManager.launchBrowser();

        browserContext = BrowserManager.createContext(browser);

        page = BrowserManager.createPage(browserContext);
    }

    /**
     * Releases all Playwright resources in the proper order.
     */
    protected void tearDown() {

        if (page != null) {
            page.close();
        }

        if (browserContext != null) {
            browserContext.close();
        }

        if (browser != null) {
            browser.close();
        }

        PlaywrightFactory.shutdown();
    }

    /**
     * Returns the active Playwright page.
     *
     * @return Active page.
     */
    protected Page getPage() {
        return page;
    }

    /**
     * Returns the active browser instance.
     *
     * @return Active browser.
     */
    protected Browser getBrowser() {
        return browser;
    }

    /**
     * Returns the active browser context.
     *
     * @return Active browser context.
     */
    protected BrowserContext getBrowserContext() {
        return browserContext;
    }

    /**
     * Captures a screenshot of the active page.
     *
     * @param fileName Name of the screenshot file.
     */
    protected void takeScreenshot(String fileName) {

        page.screenshot(
                new Page.ScreenshotOptions()
                        .setPath(
                                java.nio.file.Paths.get(
                                        "target/screenshots/" + fileName + ".png"))
                        .setFullPage(true));
    }
}