package com.deefex.bdd.pages;

import com.deefex.bdd.config.TestContext;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Objects;

public class TheInternetDynamicLoadingPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    public TheInternetDynamicLoadingPage(TestContext context) {
        this.driver = context.getDriver();
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void open(String url) {
        String safeUrl = Objects.requireNonNull(url, "url must not be null");
        driver.get(safeUrl);
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#start button")));
    }

    public void startLoading() {
        driver.findElement(By.cssSelector("#start button")).click();
    }

    public String getLoadedText() {
        String loadedText = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#finish h4"))).getText();
        return loadedText == null ? "" : loadedText;
    }
}
