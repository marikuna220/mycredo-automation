package driver;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

/**
 * პასუხისმგებელია WebDriver ინსტანციის შექმნაზე, მიწოდებაზე და დახურვაზე.
 * არ გამოიყენება implicitly wait - მხოლოდ ChromeOptions-ის კონფიგურაცია
 * და ცალკე Explicit/Fluent Wait (utils.WaitUtils).
 */
public final class DriverFactory {

    private static final ThreadLocal<WebDriver> DRIVER_THREAD_LOCAL = new ThreadLocal<>();

    private DriverFactory() {

    }

    public static void initDriver() {
        if (DRIVER_THREAD_LOCAL.get() == null) {
            WebDriverManager.chromedriver().setup();

            ChromeOptions options = new ChromeOptions();
            options.addArguments("--remote-allow-origins=*");
            options.addArguments("--start-maximized");
            options.addArguments("--disable-notifications");
            options.addArguments("--disable-popup-blocking");

            WebDriver driver = new ChromeDriver(options);
            DRIVER_THREAD_LOCAL.set(driver);
        }
    }

    public static WebDriver getDriver() {
        WebDriver driver = DRIVER_THREAD_LOCAL.get();
        if (driver == null) {
            throw new IllegalStateException(
                    "Driver არ არის ინიციალიზებული. ჯერ გამოიძახეთ DriverFactory.initDriver()");
        }
        return driver;
    }

    public static void quitDriver() {
        WebDriver driver = DRIVER_THREAD_LOCAL.get();
        if (driver != null) {
            driver.quit();
            DRIVER_THREAD_LOCAL.remove();
        }
    }
}