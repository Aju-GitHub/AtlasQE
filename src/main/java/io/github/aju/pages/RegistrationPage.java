package io.github.aju.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public final class RegistrationPage extends BasePage {

    private final Locator emailTextBox;

    private final Locator passwordTextBox;

    private final Locator confirmPasswordTextBox;

    private final Locator securityQuestion;

    private final Locator securityAnswerTextBox;

    private final Locator registerButton;

    private final Locator registrationSuccessMessage;

    public RegistrationPage(Page page) {

        super(page);

        emailTextBox = page.getByRole(
                AriaRole.TEXTBOX,
                new Page.GetByRoleOptions()
                        .setName("Email address field"));

        passwordTextBox = page.getByRole(
                AriaRole.TEXTBOX,
                new Page.GetByRoleOptions()
                        .setName("Field for the password"));

        confirmPasswordTextBox = page.getByRole(
                AriaRole.TEXTBOX,
                new Page.GetByRoleOptions()
                        .setName("Field to confirm the password"));

        securityQuestion = page.getByRole(
                AriaRole.COMBOBOX,
                new Page.GetByRoleOptions()
                        .setName("Selection list for the"));

        securityAnswerTextBox = page.getByRole(
                AriaRole.TEXTBOX,
                new Page.GetByRoleOptions()
                        .setName("Field for the answer to the"));

        registerButton = page.getByRole(
                AriaRole.BUTTON,
                new Page.GetByRoleOptions()
                        .setName("Button to complete the"));

        registrationSuccessMessage = page.getByText(
                "Registration completed");
    }

    /**
     * Enters the email address.
     *
     * @param email The email to register.
     */
    public void enterEmail(String email) {
        emailTextBox.fill(email);
    }

    /**
     * Enters the password.
     *
     * @param password The password to register.
     */
    public void enterPassword(String password) {
        passwordTextBox.fill(password);
    }

    /**
     * Confirms the password.
     *
     * @param password The password confirmation.
     */
    public void confirmPassword(String password) {
        confirmPasswordTextBox.fill(password);
    }

    /**
     * Selects the security question.
     *
     * @param question The security question to select.
     */
    public void selectSecurityQuestion(String question) {
        page.getByText("Security Question", new Page.GetByTextOptions().setExact(true))
                .click();

        page.getByRole(
                AriaRole.OPTION,
                new Page.GetByRoleOptions()
                        .setName(question)
                        .setExact(true))
                .click();
    }

    /**
     * Enters the security answer.
     *
     * @param answer The answer to the security question.
     */
    public void enterSecurityAnswer(String answer) {
        securityAnswerTextBox.fill(answer);
    }

    /**
     * Completes the registration.
     */
    public void completeRegistration() {
        registerButton.click();
    }

    /**
     * Verifies that registration completed successfully.
     */
    public void assertRegistrationSuccessful() {
        assertThat(registrationSuccessMessage).isVisible();
    }
}