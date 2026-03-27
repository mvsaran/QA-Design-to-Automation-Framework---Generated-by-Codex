package com.example.framework.base;

import com.example.framework.config.ConfigReader;
import com.example.framework.pages.LoginPage;
import org.openqa.selenium.WebDriver;
import org.testng.SkipException;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {
    protected WebDriver driver;
    protected LoginPage loginPage;

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        // Keeps mvn test runnable on fresh setups with placeholder URL.
        if (!ConfigReader.getBoolean("run.ui.tests", false)) {
            throw new SkipException("UI tests are disabled. Set run.ui.tests=true in config.properties.");
        }
        driver = DriverFactory.initializeDriver(ConfigReader.get("browser"));
        driver.get(ConfigReader.get("base.url"));
        loginPage = new LoginPage(driver);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        DriverFactory.quitDriver();
    }

    protected String getUsername() {
        return ConfigReader.get("username");
    }

    protected String getEmail() {
        return ConfigReader.get("email");
    }

    protected String getPassword() {
        return ConfigReader.get("password");
    }

    protected String getInvalidUsername() {
        return ConfigReader.get("invalid.username");
    }

    protected String getInvalidPassword() {
        return ConfigReader.get("invalid.password");
    }
}
