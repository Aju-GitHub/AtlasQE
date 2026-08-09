package io.github.aju.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public final class ReviewPage extends BasePage {

    private final Locator completePurchaseButton;

    public ReviewPage(Page page) {
        super(page);

        completePurchaseButton = page.getByRole(
                AriaRole.BUTTON,
                new Page.GetByRoleOptions()
                        .setName("Complete your purchase"));
    }

    /**
     * Completes the purchase.
     */
    public void completePurchase() {
        completePurchaseButton.click();
    }
}