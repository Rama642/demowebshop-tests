package com.demowebshop.tests;

import com.demowebshop.pages.ProductPage;
import com.demowebshop.utils.ExtentReportManager;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * ProductTest – TC012
 *
 * TC012 – Stranica proizvoda prikazuje sve ključne informacije
 */
public class ProductTest extends BaseTest {

    /**
     * TC012 – Stranica proizvoda sadrži naziv, cijenu i gumb za dodavanje.
     *
     * Koraci     : 1. Otvori URL testnog proizvoda (config: product.url)
     *              2. Provjeri naziv, cijenu i gumb "Add to cart"
     *              3. Provjeri breadcrumb navigaciju
     * Očekivano  : Naziv nije prazan, cijena nije prazna,
     *              "Add to cart" gumb je klikabilan, breadcrumb vidljiv
     */
    @Test(priority = 13,
          description = "TC012 – Provjera detalja stranice proizvoda")
    public void testProductPageDisplaysCorrectDetails() {
        extentTest = ExtentReportManager.createTest(
                "TC012 – Detalji stranice proizvoda",
                "Stranica proizvoda mora prikazati naziv, cijenu i gumb za dodavanje");

        extentTest.info("Korak 1: Otvaranje stranice proizvoda");
        ProductPage product = productPage().open(config.getProductUrl());

        extentTest.info("Korak 2: Provjera naziva proizvoda");
        String name = product.getProductName();
        Assert.assertFalse(name.isEmpty(),
                "Naziv proizvoda je prazan.");

        extentTest.info("Korak 3: Provjera cijene proizvoda");
        String price = product.getProductPrice();
        Assert.assertFalse(price.isEmpty(),
                "Cijena proizvoda je prazna.");

        extentTest.info("Korak 4: Provjera vidljivosti gumba 'Add to cart'");
        Assert.assertTrue(product.isAddToCartButtonDisplayed(),
                "Gumb 'Add to cart' nije vidljiv.");

        extentTest.info("Korak 5: Provjera breadcrumb navigacije");
        Assert.assertTrue(product.isBreadcrumbDisplayed(),
                "Breadcrumb navigacija nije prikazana.");

        extentTest.info("Produkt: '" + name + "' | Cijena: " + price);
        log.info("TC012 PASS – Produkt '{}' s cijenom '{}' prikazan ispravno", name, price);
    }
}
