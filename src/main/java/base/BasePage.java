package base;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.function.Function;


public abstract class BasePage {

    protected final WebDriver driver;
    protected final WebDriverWait wait;

    private static final int DEFAULT_TIMEOUT_SECONDS = 10;
    private static final int FLUENT_TIMEOUT_SECONDS = 15;
    private static final int FLUENT_POLLING_MILLIS = 500;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(DEFAULT_TIMEOUT_SECONDS));
    }

    /**
     * Explicit Wait - ელოდება სანამ ელემენტი გახდება ხილული, შემდეგ აბრუნებს მას.
     */
    protected WebElement waitForVisibility(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    /**
     * Explicit Wait - ელოდება სანამ ელემენტზე დაწკაპუნება იქნება შესაძლებელი.
     */
    protected WebElement waitForClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    /**
     * Fluent Wait - გამოსადეგია მაშინ, როცა ელემენტი შეიძლება ხანდახან
     * დაგვიანებით/არასტაბილურად გამოჩნდეს
     * NoSuchElementException-ს (ანუ არ ჩერდება, თუ ელემენტი ჯერ DOM-ში არ არის).
     */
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
        WebElement element = waitForClickable(locator);
        try {
            element.click();
        } catch (org.openqa.selenium.ElementClickInterceptedException e) {

            ((org.openqa.selenium.JavascriptExecutor) driver)
                    .executeScript("arguments[0].click();", element);
        }
    }

    protected void type(By locator, String text) {
        WebElement element = waitForVisibility(locator);
        try {
            element.clear();
        } catch (org.openqa.selenium.InvalidElementStateException e) {
            ((org.openqa.selenium.JavascriptExecutor) driver)
                    .executeScript("arguments[0].value = '';", element);
        }
        try {
            element.sendKeys(text);
        } catch (org.openqa.selenium.ElementNotInteractableException e) {

            ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
                    "var el = arguments[0]; var val = arguments[1];"
                            + "el.removeAttribute('readonly');"
                            + "el.value = val;"
                            + "el.dispatchEvent(new Event('input', { bubbles: true }));"
                            + "el.dispatchEvent(new Event('change', { bubbles: true }));",
                    element, text
            );
        }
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

    /**
     * ამოწმებს, ხელმისაწვდომია თუ არა ელემენტი (მაგ. disabled ღილაკია
     * თუ არა). ჯერ ელოდება ხილვადობას, შემდეგ ამოწმებს isEnabled()-ს.
     */
    protected boolean isEnabled(By locator) {
        return waitForVisibility(locator).isEnabled();
    }

    /**
     * ხელით აგზავნის blur/focusout event-ებს ელემენტზე JS-ის მეშვეობით.
     * გამოსადეგია Angular reactive ფორმებზე, სადაც ველის "touched"
     * სტატუსი (და, შესაბამისად, per-field ვალიდაციის შეცდომა) მხოლოდ
     * blur-ზე ფიქსირდება - მათ შორის ისეთ სცენარებში, როცა submit
     * ღილაკი disabled-ია და ჩვეულებრივი click() შეუძლებელია.
     */
    protected void blur(By locator) {
        WebElement element = waitForVisibility(locator);
        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
                "arguments[0].dispatchEvent(new Event('blur', { bubbles: true }));"
                        + "arguments[0].dispatchEvent(new Event('focusout', { bubbles: true }));",
                element
        );
    }

    /**
     * ამოწმებს, აქვს თუ არა ელემენტს კონკრეტული CSS კლასი
     */
    protected boolean hasClass(By locator, String className) {
        String classAttribute = waitForVisibility(locator).getAttribute("class");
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
}