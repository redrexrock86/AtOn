package by.mts.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public final class HomePage {
    private static final String URL = "https://mts.by/";
    private static final By PHONE_FIELD = By.id("connection-phone");
    private static final By AMOUNT_FIELD = By.id("connection-sum");
    private static final By COOKIE_BUTTON = By.xpath("//button[contains(text(),'Принять') or contains(text(),'Согласен') or contains(text(),'ОК')]");

    private final WebDriver driver;
    private final WebDriverWait wait;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    }

    public HomePage open() {
        driver.get(URL);
        closeCookieBanner();

        try {
            WebElement phoneField = wait.until(ExpectedConditions.visibilityOfElementLocated(PHONE_FIELD));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", phoneField);
            wait.until(ExpectedConditions.visibilityOfElementLocated(AMOUNT_FIELD));
        } catch (TimeoutException e) {
            throw new AssertionError("Поля телефона и суммы не найдены", e);
        }

        return this;
    }

    private void closeCookieBanner() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.elementToBeClickable(COOKIE_BUTTON))
                    .click();
        } catch (TimeoutException ignored) {
            // The cookie banner is optional.
        }
    }

    public TopUpNoCommissionBlock topUpNoCommission() {
        return new TopUpNoCommissionBlock(driver);
    }
}
