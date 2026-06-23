package com.demowebshop.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/**
 * LoginPage – Page Object za stranicu prijave
 * https://demowebshop.tricentis.com/login
 *
 * Sadrži sve interakcije vezane za prijavni obrazac.
 */
public class LoginPage extends BasePage {



    private static final By EMAIL_FIELD    = By.id("Email");
    private static final By PASSWORD_FIELD = By.id("Password");
    private static final By LOGIN_BUTTON   = By.cssSelector("input.login-button");
    private static final By ERROR_SUMMARY  = By.cssSelector(".validation-summary-errors");
    private static final By FIELD_ERROR    = By.cssSelector(".field-validation-error");
    private static final By REGISTER_LINK  = By.cssSelector("a.ico-register");


    public LoginPage(WebDriver driver) {
        super(driver);
    }


    public LoginPage open(String baseUrl) {
        driver.get(baseUrl + "login");
        waitForVisible(EMAIL_FIELD);
        log.info("Login stranica otvorena");
        return this;
    }

    // Akcije – unos podataka i predaja obrasca

    public LoginPage enterEmail(String email) {
        type(EMAIL_FIELD, email);
        return this;
    }

    public LoginPage enterPassword(String password) {
        type(PASSWORD_FIELD, password);
        return this;
    }

    public LoginPage clickLoginButton() {
        click(LOGIN_BUTTON);
        log.info("Klik na Login gumb");
        return this;
    }

    /**
     * Convenience metoda – kompletna prijava u jednom pozivu.
     */
    public HomePage loginWith(String email, String password) {
        enterEmail(email)
            .enterPassword(password)
            .clickLoginButton();
        log.info("Pokušaj prijave s email-om: {}", email);
        return new HomePage(driver);
    }

    // Provjere stanja

    public boolean isErrorDisplayed() {
        return isElementDisplayed(ERROR_SUMMARY);
    }

    public String getErrorMessage() {
        if (isElementDisplayed(ERROR_SUMMARY)) {
            return getText(ERROR_SUMMARY);
        }
        if (isElementDisplayed(FIELD_ERROR)) {
            return getText(FIELD_ERROR);
        }
        return "";
    }

    public boolean isOnLoginPage() {
        return getCurrentUrl().contains("/login");
    }


}
