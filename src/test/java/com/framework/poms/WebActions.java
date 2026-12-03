package com.framework.poms;

import io.qameta.allure.Allure;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.ByteArrayInputStream;
import java.time.Duration;

@Slf4j
public class WebActions {

    private final WebDriver driver;

    public WebActions(WebDriver driver) {
        this.driver = driver;
    }

    public void openUrl(String url) {
        log.info("Navegando a: {}", url);
        driver.get(url);
    }

    public boolean waitForVisibilityOf(By locator, int timeoutSeconds) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
            wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            return true;
        } catch (Exception e) {
            log.warn("Elemento no visible tras {}s: {}", timeoutSeconds, locator);
            return false;
        }
    }

    public void click(By locator, int timeoutSeconds) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
        element.click();
    }

    public void sendKeys(By locator, String text, int timeoutSeconds) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        element.clear();
        element.sendKeys(text);
    }
    public void maximizeWindow() {
        driver.manage().window().maximize();
    }

    public void navigateTo(String url) {
        log.info("Navegando a: {}", url);
        driver.get(url);
    }

    public void reportValidation(String description, boolean condition, boolean takeScreenshot) {
        log.info("Validación: {} | Resultado: {}", description, condition);
        Allure.step(description);
        if (takeScreenshot) {
            byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            Allure.addAttachment("Captura - " + description, "image/png", new ByteArrayInputStream(screenshot), ".png");
        }
        Assertions.assertTrue(condition, "Error en la validación: " + description);
    }
}