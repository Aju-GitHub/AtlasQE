package io.github.aju.tests;

import io.github.aju.config.ConfigLoader;
import io.github.aju.core.BaseTest;
import io.github.aju.pages.LoginPage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import io.github.aju.pages.HomePage;

import static org.junit.jupiter.api.Assertions.assertTrue;

import io.github.aju.pages.AccountPage;

public final class LoginTest extends BaseTest {

    @BeforeEach
    void beforeEach() {
        setUp();
    }

    @AfterEach
    void afterEach() {
        tearDown();
    }

    @Test
    void shouldLoginSuccessfully() {

        getPage().navigate(
                ConfigLoader.get("application.url"));

        HomePage homePage = new HomePage(getPage());

        homePage.dismissWelcomeBanner();
        homePage.dismissCookieMessage();

        LoginPage loginPage = new LoginPage(getPage());

        loginPage.openLoginPage();

        loginPage.login(
                ConfigLoader.get("username"),
                ConfigLoader.get("password"));

        AccountPage accountPage = new AccountPage(getPage());

        assertTrue(
                accountPage.isLoggedIn(),
                "User should be logged in successfully.");
    }
}