package com.framework.hooks;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.time.Duration;
import java.util.List;

public class DriverManager {

    private static final ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    public static void initDriver() {
        String browser = ConfigHolder.get().getBrowserType();
        List<String> args = ConfigHolder.get().getArguments();
        WebDriver webDriver;

        switch (browser) {
            case "firefox":
                FirefoxOptions firefoxOptions = new FirefoxOptions();
                if (!args.isEmpty()) firefoxOptions.addArguments(args);
                webDriver = new FirefoxDriver(firefoxOptions);
                break;
            case "edge":
                EdgeOptions edgeOptions = new EdgeOptions();
                if (!args.isEmpty()) edgeOptions.addArguments(args);
                webDriver = new EdgeDriver(edgeOptions);
                break;
            case "chrome":
            default:
                ChromeOptions chromeOptions = new ChromeOptions();
                if (!args.isEmpty()) chromeOptions.addArguments(args);
                webDriver = new ChromeDriver(chromeOptions);
                break;
        }

        int implicitMs = ConfigHolder.get().getTimeoutMillis("implicitTimeout", 5000);
        int pageLoadMs = ConfigHolder.get().getTimeoutMillis("pageLoadTimeout", 30000);

        webDriver.manage().timeouts().implicitlyWait(Duration.ofMillis(implicitMs));
        webDriver.manage().timeouts().pageLoadTimeout(Duration.ofMillis(pageLoadMs));
        driver.set(webDriver);
    }

    public static WebDriver getDriver() {
        return driver.get();
    }

    public static void quitDriver() {
        if (driver.get() != null) {
            driver.get().quit();
            driver.remove();
        }
    }
}