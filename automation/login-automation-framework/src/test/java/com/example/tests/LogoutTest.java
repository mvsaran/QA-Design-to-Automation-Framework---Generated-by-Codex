package com.example.tests;

import com.example.framework.base.BaseTest;
import com.example.framework.pages.DashboardPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LogoutTest extends BaseTest {

    @Test(description = "FT-010: Verify logout from authenticated session")
    public void logout_shouldTerminateSessionAndReturnToLoginPage() {
        // TC Mapping: FT-010
        loginPage.login(getUsername(), getPassword(), false);

        DashboardPage dashboardPage = new DashboardPage(driver);
        Assert.assertTrue(dashboardPage.isAtDashboard(), "Precondition failed: user is not on Dashboard");

        dashboardPage.clickLogout();
        Assert.assertTrue(
                dashboardPage.isRedirectedToLogin() || loginPage.isAtLoginPage(),
                "User should be redirected to Login page after logout"
        );
    }
}

