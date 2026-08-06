package base;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.ConfigReader;

import java.time.Duration;
import java.util.function.Function;

public abstract class BasePage {

    protected final WebDriver driver;
    protected final WebDriverWait wait;
    protected final Logger logger = LogManager.getLogger(getClass());

    private static final int FLUENT_TIMEOUT_SECONDS = 15;
    private static final int FLUENT_POLLING_MILLIS = 500;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getExplicitWaitSeconds()));
        PageFactory.initElements(driver, this);
    }

    //  By-locator API (ელემენტი დინამიურად შეიძლება არსებობდეს/არ არსებობდეს)

    protected WebElement waitForVisibility(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected WebElement waitForClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    protected WebElement fluentWaitForVisibility(By locator) {
        Wait<WebDriver> fluentWait = new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(FLUENT_TIMEOUT_SECONDS))
                .pollingEvery(Duration.ofMillis(FLUENT_POLLING_MILLIS))
                .ignoring(NoSuchElementException.class);

        return fluentWait.until((Function<WebDriver, WebElement>) drv -> {
            WebElement element = drv.findElement(locator);
            return element.isDisplayed() ? element : null;
        });
    }

    protected void click(By locator) {
        click(waitForClickable(locator));
    }

    protected void type(By locator, String text) {
        type(waitForVisibility(locator), text);
    }

    protected String getText(By locator) {
        return waitForVisibility(locator).getText();
    }

    protected boolean isDisplayed(By locator) {
        try {
            return waitForVisibility(locator).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    protected boolean isEnabled(By locator) {
        return waitForVisibility(locator).isEnabled();
    }

    protected void blur(By locator) {
        blur(waitForVisibility(locator));
    }

    protected boolean hasClass(By locator, String className) {
        return hasClass(waitForVisibility(locator), className);
    }

    // WebElement API (PageFactory @FindBy ველებისთვის)

    protected WebElement waitForVisibility(WebElement element) {
        return wait.until(ExpectedConditions.visibilityOf(element));
    }

    protected WebElement waitForClickable(WebElement element) {
        return wait.until(ExpectedConditions.elementToBeClickable(element));
    }

    protected void click(WebElement element) {
        WebElement target = waitForClickable(element);
        logger.info("დაწკაპუნება ელემენტზე: {}", describe(target));
        try {
            target.click();
        } catch (org.openqa.selenium.ElementClickInterceptedException e) {
            logger.warn("click ჩარეულია, ვცდი JS click-ს: {}", describe(target));
            ((org.openqa.selenium.JavascriptExecutor) driver)
                    .executeScript("arguments[0].click();", target);
        }
    }

    protected void type(WebElement element, String text) {
        WebElement target = waitForVisibility(element);
        logger.info("ტექსტის შეყვანა ველში {}: '{}'", describe(target), text);
        try {
            target.clear();
        } catch (org.openqa.selenium.InvalidElementStateException e) {
            ((org.openqa.selenium.JavascriptExecutor) driver)
                    .executeScript("arguments[0].value = '';", target);
        }
        try {
            target.sendKeys(text);
        } catch (org.openqa.selenium.ElementNotInteractableException e) {
            logger.warn("sendKeys ვერ ხერხდება, ვცდი JS-ით მნიშვნელობის ჩასმას: {}", describe(target));
            ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
                    "var el = arguments[0]; var val = arguments[1];"
                            + "el.removeAttribute('readonly');"
                            + "el.value = val;"
                            + "el.dispatchEvent(new Event('input', { bubbles: true }));"
                            + "el.dispatchEvent(new Event('change', { bubbles: true }));",
                    target, text
            );
        }
    }

    protected String getText(WebElement element) {
        return waitForVisibility(element).getText();
    }

    protected boolean isDisplayed(WebElement element) {
        try {
            return waitForVisibility(element).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    protected boolean isEnabled(WebElement element) {
        return waitForVisibility(element).isEnabled();
    }

    protected void blur(WebElement element) {
        WebElement target = waitForVisibility(element);
        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
                "arguments[0].dispatchEvent(new Event('blur', { bubbles: true }));"
                        + "arguments[0].dispatchEvent(new Event('focusout', { bubbles: true }));",
                target
        );
    }

    protected boolean hasClass(WebElement element, String className) {
        String classAttribute = waitForVisibility(element).getAttribute("class");
        if (classAttribute == null) {
            return false;
        }
        for (String singleClass : classAttribute.trim().split("\\s+")) {
            if (singleClass.equals(className)) {
                return true;
            }
        }
        return false;
    }

    private String describe(WebElement element) {
        try {
            return "<" + element.getTagName() + " id='" + element.getAttribute("id") + "'>";
        } catch (Exception e) {
            return element.toString();
        }
    }
}