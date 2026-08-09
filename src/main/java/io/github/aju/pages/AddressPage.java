package io.github.aju.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public final class AddressPage extends BasePage {

    private final Locator addNewAddressButton;
    private final Locator countryTextBox;
    private final Locator nameTextBox;
    private final Locator mobileNumberTextBox;
    private final Locator zipCodeTextBox;
    private final Locator addressTextBox;
    private final Locator cityTextBox;
    private final Locator stateTextBox;
    private final Locator submitButton;
    private final Locator addressAddedMessage;

    public AddressPage(Page page) {

        super(page);

        addNewAddressButton = page.getByRole(
                AriaRole.BUTTON,
                new Page.GetByRoleOptions()
                        .setName("Add a new address"));

        countryTextBox = page.getByRole(
                AriaRole.TEXTBOX,
                new Page.GetByRoleOptions()
                        .setName("Country"));

        nameTextBox = page.getByRole(
                AriaRole.TEXTBOX,
                new Page.GetByRoleOptions()
                        .setName("Name"));

        mobileNumberTextBox = page.getByRole(
                AriaRole.SPINBUTTON,
                new Page.GetByRoleOptions()
                        .setName("Mobile Number"));

        zipCodeTextBox = page.getByRole(
                AriaRole.TEXTBOX,
                new Page.GetByRoleOptions()
                        .setName("ZIP Code"));

        addressTextBox = page.getByRole(
                AriaRole.TEXTBOX,
                new Page.GetByRoleOptions()
                        .setName("Address"));

        cityTextBox = page.getByRole(
                AriaRole.TEXTBOX,
                new Page.GetByRoleOptions()
                        .setName("City"));

        stateTextBox = page.getByRole(
                AriaRole.TEXTBOX,
                new Page.GetByRoleOptions()
                        .setName("State"));

        submitButton = page.getByRole(
                AriaRole.BUTTON,
                new Page.GetByRoleOptions()
                        .setName("Submit"));

        addressAddedMessage = page.getByText(
                "The address at Pens has been",
                new Page.GetByTextOptions()
                        .setExact(false));
    }

    /**
     * Opens the Add New Address form.
     */
    public void openAddAddressForm() {
        addNewAddressButton.click();
    }

    /**
     * Enters a new delivery address.
     */
    public void addAddress(
            String country,
            String name,
            String mobileNumber,
            String zipCode,
            String address,
            String city,
            String state) {

        countryTextBox.fill(country);
        nameTextBox.fill(name);
        mobileNumberTextBox.fill(mobileNumber);
        zipCodeTextBox.fill(zipCode);
        addressTextBox.fill(address);
        cityTextBox.fill(city);
        stateTextBox.fill(state);

        submitButton.click();
    }

    /**
     * Selects the newly added delivery address.
     */
    public void selectAddress(String name, String address, String city) {

        Locator addressRow = page.getByRole(AriaRole.ROW)
                .filter(new Locator.FilterOptions()
                        .setHasText(name + " " + address + ", " + city))
                .last();

        addressRow.getByLabel("", new Locator.GetByLabelOptions()
                .setExact(true))
                .check();
    }

    /**
     * Verifies that the new address was successfully added.
     */
    public void assertAddressAdded() {
        assertThat(addressAddedMessage).isVisible();
    }

    /**
     * Verifies that the address was added.
     */
    public void assertAddressVisible(
            String name,
            String address,
            String city) {

        Locator addressRow = page.getByRole(AriaRole.ROW)
                .filter(new Locator.FilterOptions()
                        .setHasText(name)
                        .setHasText(address)
                        .setHasText(city))
                .last();

        assertThat(addressRow).isVisible();
    }
}