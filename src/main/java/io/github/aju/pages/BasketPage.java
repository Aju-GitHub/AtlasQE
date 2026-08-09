package io.github.aju.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public final class BasketPage extends BasePage {

    private final Locator shoppingCartButton;
    private final Locator basketHeading;
    private final Locator appleJuiceProduct;
    private final Locator checkoutButton;

    public BasketPage(Page page) {

        super(page);

        shoppingCartButton = page.getByRole(
                AriaRole.BUTTON,
                new Page.GetByRoleOptions()
                        .setName("Show the shopping cart"));

        basketHeading = page.getByRole(
                AriaRole.HEADING,
                new Page.GetByRoleOptions()
                        .setName("Your Basket"));

        appleJuiceProduct = page.getByText(
                "Apple Juice (1000ml)",
                new Page.GetByTextOptions()
                        .setExact(true));

        checkoutButton = page.getByRole(
                AriaRole.BUTTON,
                new Page.GetByRoleOptions()
                        .setName("Checkout"));
    }

    /**
     * Opens the shopping basket.
     */
    public void openBasket() {
        shoppingCartButton.click();
    }

    /**
     * Verifies that the basket page is displayed.
     */
    public void assertBasketVisible() {
        assertThat(basketHeading).isVisible();
    }

    /**
     * Verifies that Apple Juice is present in the basket.
     */
    public void assertAppleJuicePresent() {
        assertThat(appleJuiceProduct).isVisible();
    }

    /**
     * Proceeds to checkout.
     */
    public void proceedToCheckout() {
        checkoutButton.click();
    }
}