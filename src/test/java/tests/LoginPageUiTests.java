package tests;

import base.BaseTest;
import io.qameta.allure.Feature;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import utils.ConfigReader;

import java.time.Duration;

@Feature("MyCredo ავტორიზაციის გვერდი - UI ელემენტების ქცევა")
public class LoginPageUiTests extends BaseTest {

    @Test(description = "Login გვერდის ჩატვირთვის დადასტურება")
    public void loginPageHeaderIsDisplayed() {
        LoginPage loginPage = new LoginPage(driver);
        Assert.assertTrue(loginPage.isPageHeaderDisplayed(),
                "Login გვერდის header ('სისტემაში შესვლა') არ გამოჩნდა");
    }

    @Test(description = "'დაგავიწყდათ პაროლი' ლინკი გადადის password-recovery გვერდზე")
    public void forgotPasswordLinkNavigatesToPasswordRecovery() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.clickForgotPassword();

        waitForUrlToContain("password-recovery");
        Assert.assertTrue(driver.getCurrentUrl().contains("password-recovery"),
                "URL არ შეიცვალა password-recovery გვერდზე. მიმდინარე URL: " + driver.getCurrentUrl());
    }

    @Test(description = "'რეგისტრაცია' ღილაკი გადადის register გვერდზე")
    public void registerButtonNavigatesToRegisterPage() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.clickRegister();

        waitForUrlToContain("register");
        Assert.assertTrue(driver.getCurrentUrl().contains("register"),
                "URL არ შეიცვალა register გვერდზე. მიმდინარე URL: " + driver.getCurrentUrl());
    }

    @Test(description = "პაროლის toggle ხატულა შლის ტექსტს password ველიდან ხილვად მდგომარეობაში")
    public void passwordVisibilityToggleChangesInputType() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterPassword("sampleValue123");

        String typeBeforeToggle = loginPage.getPasswordFieldType();
        loginPage.togglePasswordVisibility();
        String typeAfterToggle = loginPage.getPasswordFieldType();

        Assert.assertEquals(typeBeforeToggle, "password", "Password ველი თავიდანვე უნდა იყოს დამალული");
        Assert.assertEquals(typeAfterToggle, "text", "Toggle-ის შემდეგ ველი ტექსტურად ხილვადი უნდა გახდეს");
    }

    private void waitForUrlToContain(String urlPart) {
        new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getExplicitWaitSeconds()))
                .until(ExpectedConditions.urlContains(urlPart));
    }
}