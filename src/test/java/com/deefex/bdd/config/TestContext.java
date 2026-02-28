package com.deefex.bdd.config;

import org.openqa.selenium.WebDriver;

public class TestContext {
    private WebDriver driver;

    public void startSession() {
        if (driver == null) {
            driver = WebDriverFactory.createDriver();
        }
    }

    public WebDriver getDriver() {
        if (driver == null) {
            throw new IllegalStateException("WebDriver session has not been started yet.");
        }
        return driver;
    }

    public void stopSession() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}
