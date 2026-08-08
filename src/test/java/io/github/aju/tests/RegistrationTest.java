package io.github.aju.tests;

import io.github.aju.config.ConfigLoader;
import io.github.aju.core.BaseTest;
import io.github.aju.pages.HomePage;
import io.github.aju.pages.LoginPage;
import io.github.aju.pages.RegistrationPage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public final class RegistrationTest extends BaseTest {

    @BeforeEach
    void beforeEach() {
        setUp();
    }

    @AfterEach
    void afterEach() {
        tearDown();
    }

    @Test
    void shouldRegisterSuccessfully() {

        getPage().navigate(
                ConfigLoader.get("application.url"));

        HomePage homePage = new HomePage(getPage());

        homePage.dismissWelcomeBanner();
        homePage.dismissCookieMessage();

        LoginPage loginPage = new LoginPage(getPage());

        loginPage.openLoginPage();

        getPage().getByRole(
                com.microsoft.playwright.options.AriaRole.LINK,
                new com.microsoft.playwright.Page.GetByRoleOptions()
                        .setName("Not yet a customer?"))
                .click();

        RegistrationPage registrationPage = new RegistrationPage(getPage());

        String email = "atlasqe." + System.currentTimeMillis() + "@test.com";

        registrationPage.enterEmail(email);

        registrationPage.enterPassword("AtlasQE123!");

        registrationPage.confirmPassword("AtlasQE123!");

        registrationPage.selectSecurityQuestion(
                "What's your favorite place to go hiking?");

        registrationPage.enterSecurityAnswer("Hills florida");

        registrationPage.completeRegistration();

        registrationPage.assertRegistrationSuccessful();

        takeScreenshot("registration-success");
    }
}