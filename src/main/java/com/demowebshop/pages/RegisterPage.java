package com.demowebshop.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/**
 * RegisterPage – Page Object za stranicu registracije
 * https://demowebshop.tricentis.com/register
 */
public class RegisterPage extends BasePage {



    private static final By FIRST_NAME      = By.id("FirstName");
    private static final By LAST_NAME       = By.id("LastName");
    private static final By EMAIL           = By.id("Email");
    private static final By PASSWORD        = By.id("Password");
    private static final By CONFIRM_PASS    = By.id("ConfirmPassword");
    private static final By REGISTER_BTN    = By.id("register-button");
    private static final By SUCCESS_MSG     = By.cssSelector(".result");
    private static final By FIELD_ERROR     = By.cssSelector(".field-validation-error");
    private static final By ERROR_SUMMARY   = By.cssSelector(".validation-summary-errors");



    public RegisterPage(WebDriver driver) {
        super(driver);
    }



    public RegisterPage open(String baseUrl) {
        driver.get(baseUrl + "register");
        waitForVisible(FIRST_NAME);
        log.info("Stranica registracije otvorena");
        return this;
    }



    public RegisterPage enterFirstName(String firstName) {
        type(FIRST_NAME, firstName);
        return this;
    }

    public RegisterPage enterLastName(String lastName) {
        type(LAST_NAME, lastName);
        return this;
    }

    public RegisterPage enterEmail(String email) {
        type(EMAIL, email);
        return this;
    }

    public RegisterPage enterPassword(String password) {
        type(PASSWORD, password);
        return this;
    }

    public RegisterPage enterConfirmPassword(String password) {
        type(CONFIRM_PASS, password);
        return this;
    }

    public RegisterPage clickRegisterButton() {
        click(REGISTER_BTN);
        log.info("Klik na Register gumb");
        return this;
    }

    /**
     * Fluent helper – kompletna registracija jednim pozivom.
     */




    public boolean isFieldErrorDisplayed() {
        return isElementPresent(FIELD_ERROR);
    }

    public boolean isErrorSummaryDisplayed() {
        return isElementDisplayed(ERROR_SUMMARY);
    }


    public boolean isOnRegisterPage() {
        return getCurrentUrl().contains("/register");
    }
}
