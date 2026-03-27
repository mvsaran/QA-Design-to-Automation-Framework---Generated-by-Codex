package com.example.framework.pages;

import com.example.framework.config.ConfigReader;
import com.example.framework.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoginPage {
    private final WebDriver driver;
    private final WaitUtils waitUtils;

    // Placeholder locators: update to match your application's DOM.
    private final By usernameOrEmailInput = By.id("username");
    private final By passwordInput = By.id("password");
    private final By rememberMeCheckbox = By.id("rememberMe");
    private final By loginButton = By.cssSelector("button[type='submit']");
    private final By forgotPasswordLink = By.linkText("Forgot Password");
    private final By loginErrorMessage = By.cssSelector(".login-error");
    private final By usernameRequiredMessage = By.id("username-error");
    private final By passwordRequiredMessage = By.id("password-error");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.waitUtils = new WaitUtils(driver);
    }

    public void typeUsernameOrEmail(String usernameOrEmail) {
        WebElement input = waitUtils.waitForVisible(usernameOrEmailInput);
        input.clear();
        input.sendKeys(usernameOrEmail);
    }

    public void typePassword(String password) {
        WebElement input = waitUtils.waitForVisible(passwordInput);
        input.clear();
        input.sendKeys(password);
    }

    public void setRememberMe(boolean shouldCheck) {
        WebElement checkbox = waitUtils.waitForClickable(rememberMeCheckbox);
        if (checkbox.isSelected() != shouldCheck) {
            checkbox.click();
        }
    }

    public void clickLogin() {
        waitUtils.waitForClickable(loginButton).click();
    }

    public void login(String usernameOrEmail, String password, boolean rememberMe) {
        typeUsernameOrEmail(usernameOrEmail);
        typePassword(password);
        setRememberMe(rememberMe);
        clickLogin();
    }

    public void clickForgotPassword() {
        waitUtils.waitForClickable(forgotPasswordLink).click();
    }

    public boolean isLoginErrorDisplayed() {
        return waitUtils.isVisible(loginErrorMessage);
    }

    public String getLoginErrorText() {
        return waitUtils.waitForVisible(loginErrorMessage).getText().trim();
    }

    public boolean isUsernameValidationDisplayed() {
        return waitUtils.isVisible(usernameRequiredMessage);
    }

    public boolean isPasswordValidationDisplayed() {
        return waitUtils.isVisible(passwordRequiredMessage);
    }

    public boolean isPasswordMasked() {
        String inputType = waitUtils.waitForVisible(passwordInput).getAttribute("type");
        return "password".equalsIgnoreCase(inputType);
    }

    public boolean isForgotPasswordPageOpened() {
        String configuredPath = ConfigReader.get("forgot.password.path");
        boolean matchedConfiguredPath = waitUtils.waitForUrlContains(configuredPath);
        return matchedConfiguredPath || driver.getCurrentUrl().toLowerCase().contains("forgot");
    }

    public boolean isAtLoginPage() {
        return driver.getCurrentUrl().toLowerCase().contains("login");
    }
}

