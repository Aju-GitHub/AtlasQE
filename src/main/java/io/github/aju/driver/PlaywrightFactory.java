package io.github.aju.driver;

import com.microsoft.playwright.Playwright;

/**
 * Creates, manages, and provides the Playwright instance for AtlasQE.
 *
 * This factory centralizes Playwright lifecycle management,
 * ensuring framework components remain independent of
 * Playwright initialization details.
 */
public final class PlaywrightFactory {

    private static Playwright playwright;

    private PlaywrightFactory() {
        // Prevent instantiation
    }

    /**
     * Returns the managed Playwright instance.
     *
     * @return Active Playwright instance.
     */
    public static Playwright getPlaywright() {

        if (playwright == null) {
            playwright = Playwright.create();
        }

        return playwright;
    }

    /**
     * Releases the managed Playwright instance.
     */
    public static void shutdown() {

        if (playwright != null) {
            playwright.close();
            playwright = null;
        }
    }
}