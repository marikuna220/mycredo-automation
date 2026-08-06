package pages;

import base.BasePage;
import components.ErrorMessageComponent;
import components.LanguageSelectorComponent;
import constants.Language;
import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class LoginPage extends BasePage {

    @FindBy(id = "userName")
    private WebElement usernameField;

    @FindBy(id = "newPass")
    private WebElement passwordField;

    @FindBy(id = "submitAuth")
    private WebElement loginButton;

    @FindBy(id = "placeholderAuth")
    private WebElement usernamePlaceholder;

    @FindBy(id = "placeholderPass")
    private WebElement passwordPlaceholder;

    @FindBy(id = "forgotPass")
    private WebElement forgotPasswordLink;

    @FindBy(id = "togglePass")
    private WebElement passwordVisibilityToggle;

    @FindBy(xpath = "//button[normalize-space(text())='რეგისტრაცია']")
    private WebElement registerButton;

    @FindBy(css = "#authloading .block-header-caps-20")
    private WebElement pageHeader;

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

    @Step("ცარიელი ველის ვალიდაციის შემოწმება")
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

    @Step("'დაგავიწყდათ პაროლი' ლინკზე დაწკაპუნება")
    public void clickForgotPassword() {
        click(forgotPasswordLink);
    }

    @Step("'რეგისტრაცია' ღილაკზე დაწკაპუნება")
    public void clickRegister() {
        click(registerButton);
    }

    @Step("პაროლის ხილვადობის toggle-ზე დაწკაპუნება")
    public void togglePasswordVisibility() {
        click(passwordVisibilityToggle);
    }

    public String getPasswordFieldType() {
        return waitForVisibility(passwordField).getAttribute("type");
    }

    public String getUsernamePlaceholderText() {
        return getText(usernamePlaceholder);
    }

    public String getPasswordPlaceholderText() {
        return getText(passwordPlaceholder);
    }

    public boolean isPageHeaderDisplayed() {
        return isDisplayed(pageHeader);
    }
}