package com.deefex.bdd.pages;

import com.deefex.bdd.config.TestContext;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Objects;

public class ParaBankLoginPage {
    private static final String PARA_BANK_URL = "https://parabank.parasoft.com/parabank/index.htm";

    private final WebDriver driver;
    private final WebDriverWait wait;

    public ParaBankLoginPage(TestContext context) {
        this.driver = context.getDriver();
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void open() {
        driver.get(PARA_BANK_URL);
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));
    }

    public void login(String username, String password) {
        driver.findElement(By.name("username")).sendKeys(Objects.requireNonNull(username, "username must not be null"));
        driver.findElement(By.name("password")).sendKeys(Objects.requireNonNull(password, "password must not be null"));
        driver.findElement(By.cssSelector("input.button[type='submit']")).click();
    }

    public boolean isOnAccountsOverview() {
        wait.until(ExpectedConditions.or(
                ExpectedConditions.urlContains("overview"),
                ExpectedConditions.visibilityOfElementLocated(By.xpath("//h1[contains(normalize-space(), 'Accounts Overview')]"))
        ));
        String currentUrl = driver.getCurrentUrl();
        return currentUrl != null && currentUrl.contains("overview");
    }
}
