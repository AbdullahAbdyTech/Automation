package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.time.Duration;
import java.util.logging.Level;
import java.util.logging.Logger;

public class DriverManager {

    private static final ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    public static WebDriver getDriver() {
        return driver.get();
    }

    public static void initDriver(String browser) {
        // Suppress Selenium internal warnings (CDP mismatch, DevTools, etc.)
        Logger.getLogger("org.openqa.selenium").setLevel(Level.SEVERE);

        WebDriver webDriver;

        switch (browser.toLowerCase()) {
            case "firefox":
                FirefoxOptions ffOptions = new FirefoxOptions();
                ffOptions.addArguments("--width=1920", "--height=1080");
                webDriver = new FirefoxDriver(ffOptions);
                break;
            case "edge":
                EdgeOptions edgeOptions = new EdgeOptions();
                edgeOptions.addArguments("--start-maximized");
                edgeOptions.addArguments("--disable-notifications");
                edgeOptions.addArguments("--remote-allow-origins=*");
                webDriver = new EdgeDriver(edgeOptions);
                break;
            case "chrome":
            default:
                ChromeOptions options = new ChromeOptions();
                options.addArguments("--start-maximized");
                options.addArguments("--disable-notifications");
                options.addArguments("--remote-allow-origins=*");
                // Prevent "Chrome is being controlled by automated test software" infobar
                options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
                webDriver = new ChromeDriver(options);
                break;
        }

        // Global implicit wait — gives elements time to appear before failing
        webDriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        // Page load timeout — don't hang forever if site is slow
        webDriver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
        // Script timeout
        webDriver.manage().timeouts().scriptTimeout(Duration.ofSeconds(30));

        webDriver.manage().window().maximize();
        driver.set(webDriver);
    }

    public static void quitDriver() {
        if (driver.get() != null) {
            try {
                driver.get().quit();
            } catch (Exception e) {
                // Ignore errors during quit — driver may already be dead
            } finally {
                driver.remove();
            }
        }
    }
}
