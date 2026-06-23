package com.demowebshop.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Wait;

import java.util.List;

/**
 * HomePage – Page Object za početnu stranicu
 * https://demowebshop.tricentis.com/
 *
 * Odgovornost: linkovi u headeru, navigacijska kategorija,
 *              tražilica i slider istaknuti proizvodi.
 */
public class HomePage extends BasePage {



    private static final By SEARCH_BOX     = By.id("small-searchterms");
    private static final By SEARCH_BUTTON  = By.cssSelector("input.button-1.search-box-button");
    private static final By LOGIN_LINK     = By.cssSelector("a.ico-login");
    private static final By REGISTER_LINK  = By.cssSelector("a.ico-register");
    private static final By TOP_MENU       = By.cssSelector("ul.top-menu > li > a");
    private static final By LOGO           = By.cssSelector(".header-logo");
    private static final By ACCOUNT_LINK   = By.cssSelector("a.account");
    private static final By LOGOUT_LINK    = By.cssSelector("a.ico-logout");


    public HomePage(WebDriver driver) {
        super(driver);
    }

    public HomePage open(String baseUrl) {
        driver.get(baseUrl);
        waitForVisible(LOGO);
        log.info("Početna stranica otvorena: {}", baseUrl);
        return this;
    }



    public SearchResultsPage searchFor(String keyword) {
        type(SEARCH_BOX, keyword);
        click(SEARCH_BUTTON);
        log.info("Pretraga za ključnom riječju: '{}'", keyword);
        return new SearchResultsPage(driver);
    }



    public boolean isLogoDisplayed() {
        return isElementDisplayed(LOGO);
    }

    public boolean isLoggedIn() {
        return isElementPresent(ACCOUNT_LINK);
    }



    public int getTopMenuCount() {
        return driver.findElements(TOP_MENU).size();
    }


    public void logout() {
        click(LOGOUT_LINK);
        log.info("Odjava s računa");
        waitForVisible(LOGIN_LINK);

    }

    public boolean isLoginLinkVisible() {
        return isElementDisplayed(LOGIN_LINK);
    }

    public boolean isRegisterLinkVisible() {
        return isElementDisplayed(REGISTER_LINK);
    }
}
