package io.github.aju.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public final class HomePage extends BasePage {

    private final Locator closeWelcomeBannerButton;
    private final Locator dismissCookieButton;
    private final Locator allProducts;
    private final Locator appleJuiceCard;
    private final Locator addAppleJuiceButton;
    private final Locator basketSuccessMessage;
    private final Locator basketAdditionalSuccessMessage;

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

        allProducts = page.getByText(
                "All Products",
                new Page.GetByTextOptions()
                        .setExact(true));

        appleJuiceCard = page.getByRole(AriaRole.ARTICLE)
                .filter(new Locator.FilterOptions()
                        .setHasText("Apple Juice (1000ml) 1.99¤"));

        addAppleJuiceButton = appleJuiceCard.getByLabel("Add to Basket");

        basketSuccessMessage = page.getByText(
                "Placed Apple Juice (1000ml)",
                new Page.GetByTextOptions()
                        .setExact(false));

        basketAdditionalSuccessMessage = page.getByText(
                "Added another Apple Juice (1000ml)",
                new Page.GetByTextOptions()
                        .setExact(false));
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

    /**
     * Verifies that the products section is visible.
     */
    public void assertAllProductsVisible() {
        assertThat(allProducts).isVisible();
    }

    /**
     * Adds Apple Juice (1000ml) to the basket.
     */
    public void addAppleJuiceToBasket() {
        addAppleJuiceButton.click();
    }

    /**
     * Verifies that Apple Juice was successfully added to the basket.
     */
    public void assertAppleJuiceAddedToBasket() {

        try {
            assertThat(basketSuccessMessage).isVisible();
        } catch (AssertionError e) {
            assertThat(basketAdditionalSuccessMessage).isVisible();
        }
    }

}
