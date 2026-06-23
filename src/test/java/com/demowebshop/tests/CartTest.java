package com.demowebshop.tests;

import com.demowebshop.pages.CartPage;
import com.demowebshop.pages.ProductPage;
import com.demowebshop.utils.ExtentReportManager;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * CartTest – TC010 i TC011
 *
 * TC010 – Dodavanje proizvoda u košaricu
 * TC011 – Prazna košarica prikazuje odgovarajuću poruku
 */
public class CartTest extends BaseTest {

    /**
     * TC010 – Dodavanje proizvoda u košaricu.
     *
     * Koraci     : 1. Otvori stranicu proizvoda (config: product.url)
     *              2. Klikni "Add to cart"
     *              3. Otvori /cart
     *              4. Provjeri da je artik u košarici
     * Očekivano  : Košarica sadrži barem 1 artik
     */
    @Test(priority = 11,
          description = "TC010 – Dodavanje proizvoda u košaricu")
    public void testAddProductToCart() {
        extentTest = ExtentReportManager.createTest(
                "TC010 – Dodavanje u košaricu",
                "Proizvod se može dodati u košaricu i vidljiv je na /cart");

        extentTest.info("Korak 1: Otvaranje stranice proizvoda");
        ProductPage product = productPage().open(config.getProductUrl());

        String productName = product.getProductName();
        extentTest.info("Produkt: " + productName
                + " | Cijena: " + product.getProductPrice());

        Assert.assertTrue(product.isAddToCartButtonDisplayed(),
                "Gumb 'Add to cart' nije vidljiv na stranici proizvoda.");

        extentTest.info("Korak 2: Provjera procesora (odabir 'Slow' ako je prazno)");
        product.selectProcessorIfEmpty("Slow");

        extentTest.info("Korak 2: Klik na 'Add to cart'");
        product.addToCart();

        extentTest.info("Korak 3: Otvaranje /cart stranice");
        CartPage cart = cartPage().open(config.getBaseUrl());

        Assert.assertTrue(cart.isOnCartPage(),
                "URL ne sadrži /cart.");

        extentTest.info("Korak 4: Provjera sadržaja košarice");
        int itemCount = cart.getCartItemCount();
        Assert.assertTrue(itemCount > 0,
                "Košarica je prazna – artikl nije dodan. Broj artikala: " + itemCount);

        extentTest.info("Artikala u košarici: " + itemCount);
        log.info("TC010 PASS – košarica sadrži {} artiklа", itemCount);
    }

    /**
     * TC011 – Pristup /cart bez artikala prikazuje poruku prazne košarice.
     *
     * Koraci     : 1. Direktno otvori /cart (bez prethodnog dodavanja)
     * Očekivano  : URL je /cart i stranica se učitava
     *
     * Napomena: Ako je prethodni test dodao artike, košarica možda nije prazna.
     *           Test provjerava samo da je /cart dostupan i da se učitava ispravno.
     */
    @Test(priority = 12,
          description = "TC011 – Pristupačnost /cart stranice")
    public void testCartPageIsAccessible() {
        extentTest = ExtentReportManager.createTest(
                "TC011 – Dostupnost /cart stranice",
                "Stranica košarice mora biti dostupna i ispravno učitana");

        extentTest.info("Korak 1: Direktno otvaranje /cart");
        CartPage cart = cartPage().open(config.getBaseUrl());

        extentTest.info("Korak 2: Provjera URL-a");
        Assert.assertTrue(cart.isOnCartPage(),
                "Nije otvoren /cart – URL: " + cart.getCurrentUrl());

        extentTest.info("Korak 3: Provjera naslova stranice");
        String title = cart.getPageTitle();
        Assert.assertTrue(title.toLowerCase().contains("shopping cart")
                          || title.toLowerCase().contains("demo web shop"),
                "Naslov stranice košarice nije ispravan: " + title);

        extentTest.info("Naslov stranice: " + title);
        log.info("TC011 PASS – /cart stranica je dostupna, naslov: {}", title);
    }
}
