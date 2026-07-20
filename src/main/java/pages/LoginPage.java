package pages;

import base.BasePage;
import components.ErrorMessageComponent;
import components.LanguageSelectorComponent;
import constants.Language;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.List;

/**
 * Page Object კლასი MyCredo-ს ავტორიზაციის გვერდისთვის (ძველი საიტი,
 * old.mycredo.ge, საიდანაც ხელმისაწვდომია ქართული/მეგრული/სვანური).
 */
public class LoginPage extends BasePage {

    private final By usernameField = By.id("userName");
    private final By passwordField = By.id("newPass");
    private final By loginButton = By.id("submitAuth");

    private final ErrorMessageComponent errorMessageComponent;
    private final LanguageSelectorComponent languageSelectorComponent;

    public LoginPage(WebDriver driver) {
        super(driver);
        this.errorMessageComponent = new ErrorMessageComponent(driver);
        this.languageSelectorComponent = new LanguageSelectorComponent(driver);
    }

    @Step("გვერდის ენის დაყენება: {language.displayName}")
    public LoginPage setLanguage(Language language) {
        languageSelectorComponent.selectLanguage(language);
        return this;
    }

    @Step("Username ველის შევსება")
    public LoginPage enterUsername(String username) {
        type(usernameField, username);
        return this;
    }

    @Step("Password ველის შევსება")
    public LoginPage enterPassword(String password) {
        type(passwordField, password);
        return this;
    }


    @Step("'შესვლა' ღილაკზე დაწკაპუნება ან ვალიდაციის ხელით გამოწვევა")
    public void clickLogin() {
        if (isEnabled(loginButton)) {
            click(loginButton);
        } else {
            blur(usernameField);
            blur(passwordField);
        }
    }

    /**
     * ცარიელი/invalid required ველისთვის ეს UI არ იძლევა ტექსტურ
     * ვალიდაციის შეცდომას - ერთადერთი ხილული ნიშანია submitAuth
     * ღილაკის "disabled" მდგომარეობა და ველზე დამატებული Angular-ის
     * "ng-invalid"/"ng-touched" კლასები. გამოსადეგია იმ სცენარებში,
     * სადაც username ან password ცარიელია.
     */
    @Step("ცარიელი ველის ვალიდაციის შემოწმება (disabled ღილაკი + ng-invalid კლასი)")
    public boolean isRequiredFieldValidationTriggered() {
        boolean buttonStillDisabled = !isEnabled(loginButton);
        boolean usernameMarkedInvalid = hasClass(usernameField, "ng-invalid")
                && hasClass(usernameField, "ng-touched");
        boolean passwordMarkedInvalid = hasClass(passwordField, "ng-invalid")
                && hasClass(passwordField, "ng-touched");

        return buttonStillDisabled && (usernameMarkedInvalid || passwordMarkedInvalid);
    }


    @Step("ავტორიზაციის მცდელობა")
    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }

    public List<String> getValidationErrors() {
        return errorMessageComponent.getErrorMessages();
    }

    public boolean isAnyValidationErrorDisplayed() {
        return errorMessageComponent.isAnyErrorDisplayed();
    }
}