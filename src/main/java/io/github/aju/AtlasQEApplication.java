package io.github.aju;

import com.microsoft.playwright.Browser;
import io.github.aju.driver.BrowserManager;
import io.github.aju.driver.PlaywrightFactory;

public class AtlasQEApplication {

    public static void main(String[] args) {

        System.out.println("=== AtlasQE Browser Validation ===");

        Browser browser = BrowserManager.launchBrowser();

        System.out.println("Browser launched successfully.");

        browser.close();

        PlaywrightFactory.shutdown();

        System.out.println("Browser closed successfully.");
    }
}