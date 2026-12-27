package by.mts.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class PaymentConfirmationPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    public PaymentConfirmationPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    }

    public String getDisplayedPhoneNumber() {
        By phone = By.xpath("//*[contains(text(),'Номер:')]");
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(phone));
        String text = element.getText();
        String number = text.replaceAll(".*Номер:\\s*", "").trim();
        if (number.isBlank()) {
            throw new AssertionError("Номер телефона не найден в тексте подтверждения");
        }
        return number.length() > 9 ? number.substring(number.length() - 9) : number;
    }

    public String getDisplayedAmount() {
        By amount = By.xpath("//span[contains(@class,'pay-description__cost')]");
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(amount));
        return element.getText().replace(" BYN", "").trim();
    }

    public String getAmountOnButton() {
        By button = By.xpath("//button[contains(text(),'Оплатить')]");
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(button));
        String text = element.getText();
        Matcher matcher = Pattern.compile("\\d+\\.?\\d*").matcher(text);
        if (!matcher.find()) {
            throw new AssertionError("Сумма не найдена на кнопке оплаты: " + text);
        }
        return matcher.group();
    }

    public String getCardNumberPlaceholder() {
        By input = By.xpath("//input[@placeholder='Номер карты']");
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(input));
        return element.getAttribute("placeholder");
    }

    public String getExpiryPlaceholder() {
        By input = By.xpath("//input[@placeholder='ММ / ГГ' or contains(@class,'date-input')]");
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(input));
        return element.getAttribute("placeholder");
    }

    public String getCvvPlaceholder() {
        By input = By.xpath("//input[@placeholder='CVC']");
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(input));
        return element.getAttribute("placeholder");
    }

    public boolean arePaymentLogosPresent() {
        By logos = By.cssSelector(".cards-brands img");
        List<WebElement> elements = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(logos));
        return elements.size() >= 3;
    }
}
