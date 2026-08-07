package io.github.aju.driver;

import com.microsoft.playwright.Playwright;

/**
 * Creates and provides Playwright instances for AtlasQE.
 *
 * This factory centralizes Playwright object creation,
 * ensuring framework components remain independent of
 * Playwright initialization details.
 */
public final class PlaywrightFactory {

    private PlaywrightFactory() {
        // Prevent instantiation
    }

    public static Playwright createPlaywright() {
        return Playwright.create();
    }
}