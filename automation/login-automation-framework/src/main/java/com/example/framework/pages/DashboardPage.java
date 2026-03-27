package com.example.framework.pages;

import com.example.framework.config.ConfigReader;
import com.example.framework.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;

public class DashboardPage {
    private final WebDriver driver;
    private final WaitUtils waitUtils;

    // Placeholder locators: adjust as per actual application.
    private final By welcomeMessage = By.cssSelector(".welcome-message");
    private final By userMenu = By.cssSelector("[data-testid='user-menu']");
    private final By logoutButton = By.linkText("Logout");

    public DashboardPage(WebDriver driver) {
        this.driver = driver;
        this.waitUtils = new WaitUtils(driver);
    }

    public boolean isAtDashboard() {
        String expectedPath = ConfigReader.get("dashboard.path");
        return waitUtils.waitForUrlContains(expectedPath) || driver.getCurrentUrl().toLowerCase().contains("dashboard");
    }

    public boolean isWelcomeMessageDisplayed() {
        return waitUtils.isVisible(welcomeMessage);
    }

    public void clickLogout() {
        try {
            if (waitUtils.isVisible(userMenu)) {
                driver.findElement(userMenu).click();
            }
        } catch (NoSuchElementException ignored) {
            // Some apps show logout directly without a user menu.
        }
        waitUtils.waitForClickable(logoutButton).click();
    }

    public boolean isRedirectedToLogin() {
        return waitUtils.waitForUrlContains("login");
    }
}
