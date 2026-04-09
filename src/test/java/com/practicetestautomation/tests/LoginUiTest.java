package com.practicetestautomation.tests;

import static org.assertj.core.api.Assertions.assertThat;

import com.practicetestautomation.domain.LoginExpectation;
import com.practicetestautomation.domain.LoginRules;
import com.practicetestautomation.pages.LoggedInPage;
import com.practicetestautomation.pages.LoginPage;
import java.util.stream.Stream;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

public class LoginUiTest extends BaseUiTest {

    @ParameterizedTest(name = "{0}")
    @MethodSource("loginScenarios")
    @DisplayName("Required login scenarios")
    void shouldValidateLoginBehavior(LoginExpectation expectation) {
        LoginPage loginPage = new LoginPage(driver).open();

        loginPage.login(expectation.getUsername(), expectation.getPassword());

        if (expectation.shouldSucceed()) {
            LoggedInPage loggedInPage = new LoggedInPage(driver);
            loggedInPage.waitUntilLoaded();

            assertThat(driver.getCurrentUrl()).contains(expectation.getExpectedUrlContains());
            assertThat(loggedInPage.successMessage()).containsIgnoringCase("logged in successfully");
            assertThat(loggedInPage.isLogoutVisible()).isTrue();
            return;
        }

        assertThat(loginPage.isErrorVisible()).isTrue();
        assertThat(loginPage.errorMessage()).isEqualTo(expectation.getExpectedMessage());
    }

    private static Stream<LoginExpectation> loginScenarios() {
        return Stream.of(
                LoginRules.evaluate("Test case 1: Positive LogIn", "student", "Password123"),
                LoginRules.evaluate("Test case 2: Negative username", "incorrectUser", "Password123"),
                LoginRules.evaluate("Test case 3: Negative password", "student", "incorrectPassword")
        );
    }
}
