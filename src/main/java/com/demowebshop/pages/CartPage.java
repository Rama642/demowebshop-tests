package com.demowebshop.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

/**
 * CartPage – Page Object za stranicu košarice
 * https://demowebshop.tricentis.com/cart
 */
public class CartPage extends BasePage {


    @FindBy(css = ".cart-item-row")
    private List<WebElement> cartRows;

    @FindBy(css = "td.product .product-name a")
    private List<WebElement> productNames;

    @FindBy(css = "input[name='removefromcart']")
    private List<WebElement> removeCheckboxes;

    @FindBy(css = "input[name='updatecart']")
    private WebElement updateCartButton;

    @FindBy(css = ".order-summary-content .no-data")
    private WebElement emptyCartMessage;

    @FindBy(css = ".cart-footer .order-total .product-price span")
    private WebElement totalPrice;

    @FindBy(css = "#checkout")
    private WebElement checkoutButton;

    private static final By CART_ROWS         = By.cssSelector(".cart-item-row");
    private static final By EMPTY_CART_MSG    = By.cssSelector(".order-summary-content .no-data");
    private static final By REMOVE_CHECKBOX   = By.cssSelector("input[name='removefromcart']");
    private static final By UPDATE_CART_BTN   = By.cssSelector("input[name='updatecart']");
    private static final By ORDER_TOTAL       = By.cssSelector(".cart-total .product-price span");
    private static final By CHECKOUT_BTN      = By.id("checkout");
    private static final By PRODUCT_NAME_LINK = By.cssSelector("td.product .product-name a");
    private static final By CART_HEADING      = By.cssSelector(".page-title h1");


    public CartPage(WebDriver driver) {
        super(driver);
    }

    public CartPage open(String baseUrl) {
        driver.get(baseUrl + "cart");
        waitForPresence(CART_HEADING);
        log.info("Stranica košarice otvorena");
        return this;
    }

    public CartPage removeFirstItem() {
        List<WebElement> checkboxes = driver.findElements(REMOVE_CHECKBOX);
        if (!checkboxes.isEmpty()) {
            checkboxes.get(0).click();
            click(UPDATE_CART_BTN);
            log.info("Uklonjen prvi artikl iz košarice");
        } else {
            log.warn("Nema artikala za uklanjanje");
        }
        return this;
    }


    public boolean isCartEmpty() {
        return isElementDisplayed(EMPTY_CART_MSG);
    }

    public int getCartItemCount() {
        return driver.findElements(CART_ROWS).size();
    }

    public String getEmptyCartMessage() {
        return isElementDisplayed(EMPTY_CART_MSG) ? getText(EMPTY_CART_MSG) : "";
    }

    public boolean isCheckoutButtonDisplayed() {
        return isElementDisplayed(CHECKOUT_BTN);
    }

    public boolean isOnCartPage() {
        return getCurrentUrl().contains("/cart");
    }

    public List<WebElement> getCartItems() {
        return driver.findElements(CART_ROWS);
    }
}
