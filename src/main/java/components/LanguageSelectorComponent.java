package components;

import base.BasePage;
import constants.Language;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * ენის ამრჩევი პოპაპის კომპონენტი (ძველი საიტი - old.mycredo.ge).
 * ქართული, მეგრული და სვანური დაჯგუფებულია ერთი "ქართული ოჯახის"
 * სექციაში, სადაც თითოეული ცალკე <div class="sub-language"> ბლოკშია,
 * და შიგნით <p class="paragraph-14"> შეიცავს ენის სახელს ტექსტად.
 */
public class LanguageSelectorComponent extends BasePage {

    private final By languageSwitcherButton = By.id("languageSwitcherBtn");

    // %s ჩანაცვლდება Language enum-ის displayName-ით (მაგ. "მეგრული")
    private static final String LANGUAGE_OPTION_XPATH_TEMPLATE =
            "//div[contains(@class,'sub-language')]/p[normalize-space(text())='%s']";

    public LanguageSelectorComponent(WebDriver driver) {
        super(driver);
    }

    @Step("ენის პოპაპის გახსნა")
    public void openLanguagePopup() {
        click(languageSwitcherButton);
    }

    @Step("ენის არჩევა: {language.displayName}")
    public void selectLanguage(Language language) {
        openLanguagePopup();
        By languageOption = By.xpath(
                String.format(LANGUAGE_OPTION_XPATH_TEMPLATE, language.getDisplayName())
        );
        click(languageOption);
    }
}