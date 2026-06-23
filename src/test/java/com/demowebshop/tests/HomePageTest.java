package com.demowebshop.tests;

import com.demowebshop.pages.HomePage;
import com.demowebshop.utils.ExtentReportManager;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * HomePageTest – TC006 i TC007
 *
 * TC006 – Provjera učitavanja početne stranice i ključnih elemenata
 * TC007 – Provjera navigacijskih kategorija u top meniju
 */
public class HomePageTest extends BaseTest {

    /**
     * TC006 – Početna stranica se ispravno učitava.
     *
     * Koraci     : 1. Otvori base URL
     * Očekivano  : Logo vidljiv, login i register linkovi vidljivi,
     *              naslov stranice sadrži "Demo Web Shop"
     */
    @Test(priority = 7,
          description = "TC006 – Provjera učitavanja početne stranice")
    public void testHomePageLoadsSuccessfully() {
        extentTest = ExtentReportManager.createTest(
                "TC006 – Učitavanje početne stranice",
                "Ključni elementi početne stranice moraju biti vidljivi");

        extentTest.info("Korak 1: Otvaranje base URL-a");
        HomePage home = homePage().open(config.getBaseUrl());

        extentTest.info("Korak 2: Provjera vidljivosti logotipa");
        Assert.assertTrue(home.isLogoDisplayed(),
                "Logo nije vidljiv na početnoj stranici.");

        extentTest.info("Korak 3: Provjera Login linka");
        Assert.assertTrue(home.isLoginLinkVisible(),
                "Login link nije vidljiv na početnoj stranici.");

        extentTest.info("Korak 4: Provjera Register linka");
        Assert.assertTrue(home.isRegisterLinkVisible(),
                "Register link nije vidljiv na početnoj stranici.");

        extentTest.info("Korak 5: Provjera naslova stranice");
        String title = home.getPageTitle();
        Assert.assertTrue(title.toLowerCase().contains("demo web shop"),
                "Naslov stranice ne sadrži 'Demo Web Shop'. Pronađeno: " + title);

        extentTest.info("Naslov stranice: " + title);
        log.info("TC006 PASS – početna stranica uspješno učitana. Naslov: {}", title);
    }

    /**
     * TC007 – Top navigacijski meni sadrži kategorije.
     *
     * Koraci     : 1. Otvori base URL
     *              2. Provjeri top navigacijski meni
     * Očekivano  : Meni ima barem 1 stavku (kategoriju)
     */
    @Test(priority = 8,
          description = "TC007 – Provjera navigacijskih kategorija")
    public void testNavigationCategoriesArePresent() {
        extentTest = ExtentReportManager.createTest(
                "TC007 – Navigacijske kategorije",
                "Top meni mora imati barem jednu kategoriju");

        extentTest.info("Korak 1: Otvaranje početne stranice");
        HomePage home = homePage().open(config.getBaseUrl());

        extentTest.info("Korak 2: Provjera broja stavki u top meniju");
        int menuCount = home.getTopMenuCount();

        Assert.assertTrue(menuCount > 0,
                "Top navigacijski meni je prazan – nema kategorija.");

        extentTest.info("Broj navigacijskih kategorija: " + menuCount);
        log.info("TC007 PASS – top meni ima {} kategorija", menuCount);
    }
}
