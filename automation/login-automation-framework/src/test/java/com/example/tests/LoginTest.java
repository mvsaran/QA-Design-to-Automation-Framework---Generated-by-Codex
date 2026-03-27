package com.example.tests;

import com.example.framework.base.BaseTest;
import com.example.framework.pages.DashboardPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test(description = "FT-002: Verify successful login with username")
    public void validLoginWithUsername_shouldNavigateToDashboard() {
        // TC Mapping: FT-002
        loginPage.login(getUsername(), getPassword(), false);

        DashboardPage dashboardPage = new DashboardPage(driver);
        Assert.assertTrue(dashboardPage.isAtDashboard(), "User should be on Dashboard after valid login");
        Assert.assertTrue(dashboardPage.isWelcomeMessageDisplayed(), "Welcome message should be displayed");
    }

    @Test(description = "FT-003: Verify successful login with email")
    public void validLoginWithEmail_shouldNavigateToDashboard() {
        // TC Mapping: FT-003
        loginPage.login(getEmail(), getPassword(), false);

        DashboardPage dashboardPage = new DashboardPage(driver);
        Assert.assertTrue(dashboardPage.isAtDashboard(), "User should be on Dashboard after email login");
    }

    @Test(description = "NT-002: Valid username/email with invalid password")
    public void invalidLogin_shouldShowErrorMessage() {
        // TC Mapping: NT-002
        loginPage.login(getUsername(), getInvalidPassword(), false);

        Assert.assertTrue(loginPage.isLoginErrorDisplayed(), "Error message should be displayed for invalid login");
        Assert.assertTrue(
                loginPage.getLoginErrorText().toLowerCase().contains("invalid"),
                "Error text should mention invalid credentials"
        );
    }

    @Test(description = "FT-009: Verify Forgot Password navigation")
    public void forgotPassword_shouldNavigateToResetPage() {
        // TC Mapping: FT-009
        loginPage.clickForgotPassword();

        Assert.assertTrue(loginPage.isForgotPasswordPageOpened(), "Forgot Password should open reset page");
    }
}

