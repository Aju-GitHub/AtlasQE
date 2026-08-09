package io.github.aju.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public final class DeliveryPage extends BasePage {

    private final Locator proceedToPaymentSelectionButton;
    private final Locator oneDayDeliveryOption;
    private final Locator proceedToDeliveryMethodButton;

    public DeliveryPage(Page page) {
        super(page);

        proceedToPaymentSelectionButton = page.getByRole(
                AriaRole.BUTTON,
                new Page.GetByRoleOptions()
                        .setName("Proceed to payment selection"));

        oneDayDeliveryOption = page.getByRole(
                AriaRole.ROW,
                new Page.GetByRoleOptions()
                        .setName("One Day Delivery 0.99¤ 1 Days"))
                .getByLabel(
                        "",
                        new Locator.GetByLabelOptions()
                                .setExact(true));

        proceedToDeliveryMethodButton = page.getByRole(
                AriaRole.BUTTON,
                new Page.GetByRoleOptions()
                        .setName("Proceed to delivery method"));
    }

    /**
     * Proceeds from address selection to delivery selection.
     */
    public void proceedToDeliverySelection() {
        proceedToPaymentSelectionButton.click();
    }

    /**
     * Selects One Day Delivery.
     */
    public void selectOneDayDelivery() {
        oneDayDeliveryOption.check();
    }

    /**
     * Proceeds from delivery selection to payment selection.
     */
    public void proceedToPaymentMethod() {
        proceedToDeliveryMethodButton.click();
    }
}