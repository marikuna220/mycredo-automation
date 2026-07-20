package components;

import base.BasePage;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class ErrorMessageComponent extends BasePage {

    private static final int CREDENTIALS_ERROR_TIMEOUT_SECONDS = 20;

    private final By fieldErrorLocator = By.cssSelector("crd-error.form-field-error");

    private final By credentialsErrorLocator =
            By.xpath("//*[contains(normalize-space(text()), 'მონაცემები არასწორია')]");

    private final WebDriverWait credentialsWait;

    public ErrorMessageComponent(WebDriver driver) {
        super(driver);
        this.credentialsWait = new WebDriverWait(driver, Duration.ofSeconds(CREDENTIALS_ERROR_TIMEOUT_SECONDS));
    }

    @Step("ვალიდაციის შეცდომის მესიჯების წაკითხვა")
    public List<String> getErrorMessages() {
        credentialsWait.until(driver -> {
            for (WebElement element : driver.findElements(fieldErrorLocator)) {
                if (!element.getText().isBlank()) {
                    return true;
                }
            }
            for (WebElement element : driver.findElements(credentialsErrorLocator)) {
                if (!element.getText().isBlank()) {
                    return true;
                }
            }
            return false;
        });

        List<String> messages = new ArrayList<>();

        for (WebElement element : driver.findElements(fieldErrorLocator)) {
            String text = element.getText();
            if (!text.isBlank()) {
                messages.add(text);
            }
        }

        for (WebElement element : driver.findElements(credentialsErrorLocator)) {
            String text = element.getText();
            if (!text.isBlank()) {
                messages.add(text);
            }
        }

        return messages;
    }

    @Step("შემოწმება: გამოჩნდა თუ არა რომელიმე ვალიდაციის შეცდომა")
    public boolean isAnyErrorDisplayed() {
        return !driver.findElements(fieldErrorLocator).isEmpty()
                || !driver.findElements(credentialsErrorLocator).isEmpty();
    }
}