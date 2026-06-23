package com.demowebshop.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;
import java.util.stream.Collectors;

/**
 * SearchResultsPage – Page Object za stranicu rezultata pretrage
 * https://demowebshop.tricentis.com/search?q=...
 */
public class SearchResultsPage extends BasePage {



    private static final By PRODUCT_ITEMS   = By.cssSelector(".product-item");
    private static final By NO_RESULT       = By.cssSelector(".result");
    private static final By SEARCH_HEADING  = By.cssSelector(".page-title h1");


    public SearchResultsPage(WebDriver driver) {
        super(driver);
    }



    /**
     * Vraća broj pronađenih produkata.
     * Eksplicitno čeka da se DOM popuni (važno za sporije stranice).
     */
    public int getResultCount() {
        try {
            waitForPresence(SEARCH_HEADING);
            // Kratka pauza da se lista producata renderira
            Thread.sleep(500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        return driver.findElements(PRODUCT_ITEMS).size();
    }


    public boolean isNoResultMessageDisplayed() {
        return isElementDisplayed(NO_RESULT);
    }

    public String getNoResultMessage() {
        return isElementDisplayed(NO_RESULT) ? getText(NO_RESULT) : "";
    }



    public boolean isOnSearchPage() {
        return getCurrentUrl().contains("/search");
    }


}
