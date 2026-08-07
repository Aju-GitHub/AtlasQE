package io.github.aju.pages;

import com.microsoft.playwright.Page;

/**
 * Base class for all Page Objects in AtlasQE.
 *
 * Provides common page functionality shared across
 * framework page implementations.
 */
public abstract class BasePage {

    protected final Page page;

    protected BasePage(Page page) {
        this.page = page;
    }

}