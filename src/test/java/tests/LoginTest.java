package tests;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import pages.SecurePage;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class LoginTest extends BaseTest {

    @Test
    void successfulLogin() {

        loginPage.login(
                "tomsmith",
                "SuperSecretPassword!"
        );

        String currentUrl = driver.getCurrentUrl();

        assertTrue(
                currentUrl.contains("/secure"),
                "User should be redirected to the secure page after login"
        );
    }

    @Test
    void invalidLogin() {

        loginPage.login(
                "wronguser",
                "wrongpassword"
        );

        String errorMessage = loginPage.getErrorMessage();

        assertTrue(
                errorMessage.contains("Your username is invalid"),
                "An invalid username error should be displayed"
        );
    }

    @Test
    void successfulLogout() {

        loginPage.login(
                "tomsmith",
                "SuperSecretPassword!"
        );

        SecurePage securePage = new SecurePage(driver);

        assertTrue(
                securePage.isLogoutButtonDisplayed(),
                "Logout button should be displayed after successful login"
        );

        securePage.logout();

        assertTrue(
                driver.getCurrentUrl().contains("/login"),
                "User should be redirected to the login page after logout"
        );
    }

    @ParameterizedTest
    @CsvSource({
            "wronguser, wrongpassword, Your username is invalid",
            "tomsmith, wrongpassword, Your password is invalid",
            "wronguser, SuperSecretPassword!, Your username is invalid"
    })
    void invalidLoginWithDifferentCredentials(
            String username,
            String password,
            String expectedMessage
    ) {

        loginPage.login(username, password);

        String errorMessage = loginPage.getErrorMessage();

        assertTrue(
                errorMessage.contains(expectedMessage),
                "Expected error message: " + expectedMessage
        );
    }
}