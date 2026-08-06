package base;

import driver.DriverFactory;
import io.qameta.allure.Allure;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import utils.ConfigReader;

import java.io.ByteArrayInputStream;
import java.time.Duration;

public abstract class BaseTest {

    protected WebDriver driver;
    private static final Logger LOGGER = LogManager.getLogger(BaseTest.class);

    private static final By OLD_SITE_LINK = By.cssSelector("a[href*='" + ConfigReader.getOldSiteUrlPart() + "']");

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        DriverFactory.initDriver();
        driver = DriverFactory.getDriver();
        LOGGER.info("ვხსნით: {}", ConfigReader.getBaseUrl());
        driver.get(ConfigReader.getBaseUrl());

        navigateToOldSiteViaBanner();
    }

    private void navigateToOldSiteViaBanner() {
        String originalWindow = driver.getWindowHandle();

        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(OLD_SITE_LINK))
                .click();

        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(d -> d.getWindowHandles().size() > 1);

        for (String windowHandle : driver.getWindowHandles()) {
            if (!windowHandle.equals(originalWindow)) {
                driver.switchTo().window(windowHandle);
                break;
            }
        }

        new WebDriverWait(driver, Duration.ofSeconds(15))
                .until(ExpectedConditions.urlContains(ConfigReader.getOldSiteUrlPart()));
        LOGGER.info("გადავედით ძველ საიტზე: {}", driver.getCurrentUrl());
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        if (result.getStatus() == ITestResult.FAILURE && driver != null) {
            LOGGER.error("ტესტი ჩავარდა: {}", result.getName());
            try {
                byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
                Allure.addAttachment("Screenshot - " + result.getName(), new ByteArrayInputStream(screenshot));
            } catch (Exception ignored) {
            }
        }
        DriverFactory.quitDriver();
    }
}