package com.demowebshop.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/**
 * ProductPage – Page Object za stranicu pojedinog proizvoda.
 * Primjer: https://demowebshop.tricentis.com/simple-computer
 */


/**
 * ProductPage – Page Object za stranicu pojedinog proizvoda.
 * Primjer: https://demowebshop.tricentis.com/simple-computer
 */
public class ProductPage extends BasePage {



    private WebElement reviewLinks;



    private static final By PRODUCT_NAME      = By.cssSelector(".product-name h1");
    private static final By PRODUCT_PRICE     = By.cssSelector(".price.actual-price");

    private static final By PRODUCT_PROCESSOR = By.id("product_attribute_75_5_31_96");

    private static final By ADD_TO_CART_BTN   = By.cssSelector("input.button-1.add-to-cart-button");
    private static final By SUCCESS_NOTIF     = By.cssSelector(".bar-notification.success .content");
    private static final By NOTIF_CLOSE       = By.cssSelector(".bar-notification .close");
    private static final By BREADCRUMB        = By.cssSelector(".breadcrumb");



    public ProductPage(WebDriver driver) {
        super(driver);
    }


    public ProductPage open(String productUrl) {
        driver.get(productUrl);
        waitForVisible(PRODUCT_NAME);
        log.info("Stranica proizvoda otvorena: {}", productUrl);
        return this;
    }




    public void selectProcessorIfEmpty(String processorType) {
        try {
            WebElement slowProcessorRadio = driver.findElement(PRODUCT_PROCESSOR);

            if (!slowProcessorRadio.isSelected()) {
                click(PRODUCT_PROCESSOR);
                log.info("Odabran procesor: {}", processorType);
            } else {
                log.info("Procesor '{}' je već bio odabran.", processorType);
            }
        } catch (Exception e) {

            log.info("Ovaj proizvod nema opciju procesora ili element nije pronađen.");
        }
    }

    public ProductPage addToCart() {
        scrollToElement(ADD_TO_CART_BTN);
        click(ADD_TO_CART_BTN);
        log.info("Klik na 'Dodaj u košaricu' za: {}", getProductName());
        // Čekaj success notifikaciju
        try {
            waitForVisible(SUCCESS_NOTIF);
        } catch (Exception e) {
            log.warn("Success notifikacija nije prikazana u očekivanom roku");
        }
        return this;
    }



    public String getProductName() {
        return getText(PRODUCT_NAME);
    }

    public String getProductPrice() {
        return getText(PRODUCT_PRICE);
    }

    public boolean isAddToCartButtonDisplayed() {
        return isElementDisplayed(ADD_TO_CART_BTN);
    }

    public boolean isSuccessNotificationDisplayed() {
        return isElementDisplayed(SUCCESS_NOTIF);
    }

    public String getSuccessNotificationText() {
        return isElementDisplayed(SUCCESS_NOTIF) ? getText(SUCCESS_NOTIF) : "";
    }

    public boolean isBreadcrumbDisplayed() {
        return isElementDisplayed(BREADCRUMB);
    }

    public CartPage goToCart(String baseUrl) {
        driver.get(baseUrl + "cart");
        return new CartPage(driver);
    }
}