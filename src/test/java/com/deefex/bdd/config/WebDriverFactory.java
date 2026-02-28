package com.deefex.bdd.config;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.time.Duration;
import java.util.Locale;

public final class WebDriverFactory {
    private WebDriverFactory() {
    }

    public static WebDriver createDriver() {
        String browserProperty = System.getProperty("browser");
        String browser = browserProperty == null || browserProperty.isBlank()
                ? "chrome"
                : browserProperty.trim().toLowerCase(Locale.ROOT);
        if (!"chrome".equalsIgnoreCase(browser)) {
            throw new IllegalArgumentException("Unsupported browser: " + browser + ". Use -Dbrowser=chrome.");
        }

        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();
        String headlessProperty = System.getProperty("headless");
        boolean headless = headlessProperty == null || Boolean.parseBoolean(headlessProperty);
        if (headless) {
            options.addArguments("--headless=new");
        }
        options.addArguments("--window-size=1440,900");
        options.addArguments("--disable-gpu");
        options.addArguments("--no-sandbox");

        WebDriver driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(java.util.Objects.requireNonNull(Duration.ZERO));
        return driver;
    }
}
