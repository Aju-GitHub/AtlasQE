package io.github.aju.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public final class PaymentPage extends BasePage {

    private final Locator addNewCardButton;
    private final Locator cardNameTextBox;
    private final Locator cardNumberInput;
    private final Locator expiryMonthSelect;
    private final Locator expiryYearSelect;
    private final Locator submitButton;
    private final Locator cardSavedMessage;
    private final Locator proceedToReviewButton;

    public PaymentPage(Page page) {

        super(page);

        addNewCardButton = page.getByRole(
                AriaRole.BUTTON,
                new Page.GetByRoleOptions()
                        .setName("Add new card Add a credit or debit"));

        cardNameTextBox = page.getByRole(
                AriaRole.TEXTBOX,
                new Page.GetByRoleOptions()
                        .setName("Name"));

        cardNumberInput = page.getByRole(
                AriaRole.SPINBUTTON,
                new Page.GetByRoleOptions()
                        .setName("Card Number"));

        expiryMonthSelect = page.getByLabel("Expiry Month");

        expiryYearSelect = page.getByLabel("Expiry Year");

        submitButton = page.getByRole(
                AriaRole.BUTTON,
                new Page.GetByRoleOptions()
                        .setName("Submit"));

        cardSavedMessage = page.getByText(
                "Your card ending with",
                new Page.GetByTextOptions()
                        .setExact(false));

        proceedToReviewButton = page.getByRole(
                AriaRole.BUTTON,
                new Page.GetByRoleOptions()
                        .setName("Proceed to review"));
    }

    /**
     * Opens the form to add a new payment card.
     */
    public void openAddNewCard() {
        addNewCardButton.click();
    }

    /**
     * Enters the cardholder name.
     *
     * @param name cardholder name
     */
    public void enterCardName(String name) {
        cardNameTextBox.fill(name);
    }

    /**
     * Enters the card number.
     *
     * @param cardNumber card number
     */
    public void enterCardNumber(String cardNumber) {
        cardNumberInput.fill(cardNumber);
    }

    /**
     * Selects the card expiry month.
     *
     * @param month expiry month option value
     */
    public void selectExpiryMonth(String month) {
        expiryMonthSelect.selectOption(month);
    }

    /**
     * Selects the card expiry year.
     *
     * @param year expiry year option value
     */
    public void selectExpiryYear(String year) {
        expiryYearSelect.selectOption(year);
    }

    /**
     * Saves the new payment card.
     */
    public void saveCard() {
        submitButton.click();
    }

    /**
     * Verifies that the card was successfully saved.
     *
     * The last four digits are intentionally not hard-coded.
     */
    public void assertCardSaved() {
        assertThat(cardSavedMessage).isVisible();
    }

    /**
     * Selects a saved payment card using its last four digits.
     *
     * @param cardEnding last four digits of the saved card
     */
    public void selectSavedCard(String cardEnding) {

        Locator cardRow = page.getByRole(AriaRole.ROW)
                .filter(new Locator.FilterOptions()
                        .setHasText(cardEnding));

        cardRow.getByRole(AriaRole.RADIO).check();
    }

    /**
     * Proceeds to the review step.
     */
    public void proceedToReview() {
        proceedToReviewButton.click();
    }
}