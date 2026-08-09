package io.github.aju.tests;

import io.github.aju.config.ConfigLoader;
import io.github.aju.core.BaseTest;
import io.github.aju.pages.AccountPage;
import io.github.aju.pages.BasketPage;
import io.github.aju.pages.HomePage;
import io.github.aju.pages.LoginPage;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import io.github.aju.pages.AddressPage;
import io.github.aju.pages.DeliveryPage;

import io.github.aju.pages.PaymentPage;

import io.github.aju.pages.ReviewPage;

public final class ProductBasketTest extends BaseTest {

    @BeforeEach
    void beforeEach() {
        setUp();
    }

    @AfterEach
    void afterEach() {
        tearDown();
    }

    @Test
    void shouldCompleteAppleJuicePurchaseSuccessfully() {

        getPage().navigate(
                ConfigLoader.get("application.url"));

        HomePage homePage = new HomePage(getPage());

        homePage.dismissWelcomeBanner();
        homePage.dismissCookieMessage();

        homePage.assertAllProductsVisible();

        LoginPage loginPage = new LoginPage(getPage());

        loginPage.openLoginPage();

        loginPage.login(
                ConfigLoader.get("username"),
                ConfigLoader.get("password"));

        AccountPage accountPage = new AccountPage(getPage());

        accountPage.assertLoggedIn();

        accountPage.assertLoggedInUser(
                ConfigLoader.get("username"));

        accountPage.closeAccountMenu();

        homePage.addAppleJuiceToBasket();

        homePage.assertAppleJuiceAddedToBasket();

        BasketPage basketPage = new BasketPage(getPage());

        basketPage.openBasket();

        basketPage.assertBasketVisible();

        basketPage.assertAppleJuicePresent();

        basketPage.proceedToCheckout();

        AddressPage addressPage = new AddressPage(getPage());

        addressPage.openAddAddressForm();

        addressPage.addAddress(
                "India",
                "John",
                "9995775363",
                "678100",
                "Hills Avenenue",
                "Pens",
                "Pensilvania");

        addressPage.assertAddressAdded();

        addressPage.assertAddressVisible(
                "John",
                "Hills Avenenue",
                "Pens");

        addressPage.selectAddress(
                "John",
                "Hills Avenenue",
                "Pens");

        DeliveryPage deliveryPage = new DeliveryPage(getPage());

        deliveryPage.proceedToDeliverySelection();

        deliveryPage.selectOneDayDelivery();

        deliveryPage.proceedToPaymentMethod();

        PaymentPage paymentPage = new PaymentPage(getPage());

        paymentPage.selectSavedCard("0040");

        paymentPage.proceedToReview();

        ReviewPage reviewPage = new ReviewPage(getPage());

        reviewPage.completePurchase();

        takeScreenshot("purchase-completed");
    }
}