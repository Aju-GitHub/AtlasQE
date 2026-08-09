package io.github.aju.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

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
        public void assertLoggedIn() {

                accountMenuButton.click();

                assertThat(logoutMenuItem).isVisible();
        }

        /**
         * Verifies the logged-in user's email in the account menu.
         *
         * @param expectedEmail expected account email
         */
        public void assertLoggedInUser(String expectedEmail) {

                Locator userProfileMenuItem = page.getByRole(
                                AriaRole.MENUITEM,
                                new Page.GetByRoleOptions()
                                                .setName("Go to user profile"));

                assertThat(userProfileMenuItem).containsText(expectedEmail);
        }

        /**
         * Closes the account menu.
         */
        public void closeAccountMenu() {
                Locator overlay = page.locator(".cdk-overlay-backdrop");

                if (overlay.isVisible()) {
                        overlay.click();
                        assertThat(overlay).isHidden();
                }
        }
}