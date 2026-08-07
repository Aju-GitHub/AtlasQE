package io.github.aju.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public final class HomePage extends BasePage {

    private final Locator closeWelcomeBannerButton;

    private final Locator dismissCookieButton;

    public HomePage(Page page) {
        super(page);

        closeWelcomeBannerButton = page.getByRole(
                AriaRole.BUTTON,
                new Page.GetByRoleOptions()
                        .setName("Close Welcome Banner"));

        dismissCookieButton = page.getByRole(
                AriaRole.BUTTON,
                new Page.GetByRoleOptions()
                        .setName("dismiss cookie message"));
    }

    /**
     * Closes the welcome banner.
     */
    public void dismissWelcomeBanner() {
        closeWelcomeBannerButton.click();
    }

    /**
     * Dismisses the cookie consent message.
     */
    public void dismissCookieMessage() {
        dismissCookieButton.click();
    }

}
