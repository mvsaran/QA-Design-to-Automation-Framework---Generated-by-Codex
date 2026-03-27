package com.example.tests;

import com.example.framework.base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ValidationTest extends BaseTest {

    @Test(description = "FT-004: Verify mandatory validation for blank Username/Email")
    public void blankUsername_shouldShowValidationMessage() {
        // TC Mapping: FT-004
        loginPage.typePassword(getPassword());
        loginPage.clickLogin();

        Assert.assertTrue(
                loginPage.isUsernameValidationDisplayed(),
                "Validation for blank Username/Email should be displayed"
        );
    }

    @Test(description = "FT-005: Verify mandatory validation for blank Password")
    public void blankPassword_shouldShowValidationMessage() {
        // TC Mapping: FT-005
        loginPage.typeUsernameOrEmail(getUsername());
        loginPage.clickLogin();

        Assert.assertTrue(
                loginPage.isPasswordValidationDisplayed(),
                "Validation for blank Password should be displayed"
        );
    }

    @Test(description = "NT-008: Password visibility in UI")
    public void passwordField_shouldRemainMasked() {
        // TC Mapping: NT-008
        loginPage.typePassword(getPassword());

        Assert.assertTrue(loginPage.isPasswordMasked(), "Password field input type should be 'password'");
    }
}

