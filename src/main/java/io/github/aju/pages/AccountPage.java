package io.github.aju.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public final class AccountPage extends BasePage {

    private final Locator accountMenuButton;

    private final Locator logoutMenuItem;

    public AccountPage(Page page) {

        super(page);

        accountMenuButton = page.getByRole(
                AriaRole.BUTTON,
                new Page.GetByRoleOptions()
                        .setName("Show/hide account menu"));

        logoutMenuItem = page.getByRole(
                AriaRole.MENUITEM,
                new Page.GetByRoleOptions()
                        .setName("Logout"));
    }

    /**
     * Returns whether the user is currently logged in.
     *
     * @return true if the Logout menu item is visible.
     */
    public boolean isLoggedIn() {

        accountMenuButton.click();

        return logoutMenuItem.isVisible();
    }
}