package tests;

import base.BaseTest;
import constants.Language;
import dataproviders.LoginDataProvider;
import io.qameta.allure.Feature;
import io.qameta.allure.Step;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import pages.LoginPage;

import java.util.List;

/**
 * MyCredo ავტორიზაციის ნეგატიური ტესტ-ქეისები.
 * ერთი @Test მეთოდი, რომელიც DataProvider-ის მეშვეობით 12-ჯერ გაეშვება
 * (4 სცენარი x 3 ენა) - თითოეული ცალკე TestNG ტესტად ჩაითვლება და
 * ცალკე გამოჩნდება Allure რეპორტში.
 */
@Feature("MyCredo ავტორიზაცია - ნეგატიური ქეისები")
public class LoginNegativeTests extends BaseTest {

    @Test(dataProvider = "invalidLoginData", dataProviderClass = LoginDataProvider.class)
    public void invalidLoginShowsValidationError(Language language,
                                                 String username,
                                                 String password,
                                                 String scenarioDescription) {

        logTestScenario(language.getDisplayName(), scenarioDescription);

        LoginPage loginPage = new LoginPage(driver);
        loginPage.setLanguage(language);
        loginPage.login(username, password);

        SoftAssert softAssert = new SoftAssert();

        // ორივე ველი შევსებულია (თუნდაც არასწორი მონაცემით) - submitAuth
        // enabled-ია, ფორმა server-ს მიემართება და ტექსტური
        // credentials-error ბანერი ჩნდება. ცარიელი ველის სცენარებში კი
        // ეს UI ტექსტურ შეცდომას საერთოდ არ იძლევა - submitAuth disabled
        // რჩება და ვალიდაცია მხოლოდ ng-invalid/ng-touched კლასებით და
        // ღილაკის disabled მდგომარეობით ჩანს.
        boolean bothFieldsFilled = !username.isBlank() && !password.isBlank();

        if (bothFieldsFilled) {
            List<String> errors = loginPage.getValidationErrors();
            softAssert.assertFalse(errors.isEmpty(),
                    "მოსალოდნელი იყო credentials-error ბანერის გამოჩენა, მაგრამ ვერცერთი ვერ ვიპოვეთ. "
                            + "ენა: " + language.getDisplayName() + ", სცენარი: " + scenarioDescription);
        } else {
            boolean validationTriggered = loginPage.isRequiredFieldValidationTriggered();
            softAssert.assertTrue(validationTriggered,
                    "მოსალოდნელი იყო ცარიელი ველის ვალიდაცია (disabled ღილაკი + ng-invalid კლასი), "
                            + "მაგრამ არ დაფიქსირდა. "
                            + "ენა: " + language.getDisplayName() + ", სცენარი: " + scenarioDescription);
        }

        softAssert.assertAll();
    }

    /**
     * ცალკე @Step მეთოდი მხოლოდ Allure რეპორტში
     * ჩვენებისთვის (ენა + სცენარის აღწერა ცალკე ხაზად).
     */
    @Step("ტესტის სცენარი: {1} (ენა: {0})")
    private void logTestScenario(String languageName, String scenarioDescription) {
        // სხეული ცარიელია - ეს მეთოდი მხოლოდ Allure Step-ის დასამატებლადაა
    }
}