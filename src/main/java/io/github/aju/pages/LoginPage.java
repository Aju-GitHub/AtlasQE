package io.github.aju.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public final class LoginPage extends BasePage {

    private final Locator accountMenuButton;
    private final Locator loginMenuItem;
    private final Locator emailTextBox;
    private final Locator passwordTextBox;
    private final Locator loginButton;
    private final Locator invalidCredentialsMessage;

    public LoginPage(Page page) {

        super(page);

        accountMenuButton = page.getByRole(
                AriaRole.BUTTON,
                new Page.GetByRoleOptions()
                        .setName("Show/hide account menu"));

        loginMenuItem = page.getByRole(
                AriaRole.MENUITEM,
                new Page.GetByRoleOptions()
                        .setName("Go to login page"));

        emailTextBox = page.getByRole(
                AriaRole.TEXTBOX,
                new Page.GetByRoleOptions()
                        .setName("Text field for the login email"));

        passwordTextBox = page.getByRole(
                AriaRole.TEXTBOX,
                new Page.GetByRoleOptions()
                        .setName("Text field for the login password"));
        loginButton = page.getByRole(
                AriaRole.BUTTON,
                new Page.GetByRoleOptions()
                        .setName("Login")
                        .setExact(true));

        invalidCredentialsMessage = page.getByText(
                "Invalid email or password.",
                new Page.GetByTextOptions()
                        .setExact(true));

    }

    /**
     * Opens the login page from the account menu.
     */
    public void openLoginPage() {
        accountMenuButton.click();
        loginMenuItem.click();
    }

    /**
     * Enters the email address into the login email field.
     *
     * @param email The email to enter.
     */
    public void enterEmail(String email) {
        emailTextBox.fill(email);
    }

    /**
     * Enters the password into the login password field.
     *
     * @param password The password to enter.
     */
    public void enterPassword(String password) {
        passwordTextBox.fill(password);
    }

    /**
     * Clicks the login button.
     */
    public void clickLogin() {
        loginButton.click();
    }

    /**
     * Completes the login process.
     *
     * @param email    The email to use for login.
     * @param password The password to use for login.
     */
    public void login(String email, String password) {

        enterEmail(email);
        enterPassword(password);
        clickLogin();
    }

    /**
     * Verifies that invalid credentials were rejected.
     */
    public void assertInvalidCredentialsMessage() {
        assertThat(invalidCredentialsMessage).isVisible();
    }

}
