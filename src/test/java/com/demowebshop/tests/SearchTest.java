package com.demowebshop.tests;

import com.demowebshop.pages.HomePage;
import com.demowebshop.pages.SearchResultsPage;
import com.demowebshop.utils.ExtentReportManager;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * SearchTest – TC008 i TC009
 *
 * TC008 – Pretraga s valjanom ključnom riječju vraća rezultate
 * TC009 – Pretraga koja ne pronalazi ništa prikazuje odgovarajuću poruku
 */
public class SearchTest extends BaseTest {

    /**
     * TC008 – Pretraga za "laptop" vraća barem jedan rezultat.
     *
     * Koraci     : 1. Otvori početnu stranicu
     *              2. Unesi "laptop" u tražilicu i pokreni pretragu
     *              3. Provjeri listu rezultata
     * Očekivano  : Barem jedan produkt u rezultatima,
     *              URL sadrži /search
     */
    @Test(priority = 9,
          description = "TC008 – Pretraga s valjanom ključnom riječju")
    public void testSearchWithValidKeyword() {
        extentTest = ExtentReportManager.createTest(
                "TC008 – Valjana pretraga",
                "Pretraga za '" + config.getValidSearchKw() + "' mora vratiti rezultate");

        String keyword = config.getValidSearchKw();

        extentTest.info("Korak 1: Otvaranje početne stranice");
        HomePage home = homePage().open(config.getBaseUrl());

        extentTest.info("Korak 2: Pretraga za '" + keyword + "'");
        SearchResultsPage results = home.searchFor(keyword);

        extentTest.info("Korak 3: Provjera URL-a stranice rezultata");
        Assert.assertTrue(results.isOnSearchPage(),
                "URL ne sadrži /search nakon pretrage.");

        extentTest.info("Korak 4: Provjera broja rezultata");
        int count = results.getResultCount();
        Assert.assertTrue(count > 0,
                "Pretraga za '" + keyword + "' nije vratila rezultate. Pronađeno: " + count);

        extentTest.info("Pronađeno rezultata: " + count + " za ključnu riječ: '" + keyword + "'");
        log.info("TC008 PASS – pretraga za '{}' vratila {} rezultata", keyword, count);
    }

    /**
     * TC009 – Pretraga za nepostojeći pojam prikazuje "no result" poruku.
     *
     * Koraci     : 1. Otvori početnu stranicu
     *              2. Unesi nepostojeći pojam i pokreni pretragu
     *              3. Provjeri prikaz poruke "Nema rezultata"
     * Očekivano  : Prikazana poruka o nema rezultata, 0 produkata u listi
     */
    @Test(priority = 10,
          description = "TC009 – Pretraga bez rezultata")
    public void testSearchWithNoResults() {
        extentTest = ExtentReportManager.createTest(
                "TC009 – Pretraga bez rezultata",
                "Pretraga za nepostojećim pojmom mora prikazati 'No products were found that matched your criteria.' poruku");

        String keyword = config.getInvalidSearchKw();

        extentTest.info("Korak 1: Otvaranje početne stranice");
        HomePage home = homePage().open(config.getBaseUrl());

        extentTest.info("Korak 2: Pretraga za nepostojećim pojmom '" + keyword + "'");
        SearchResultsPage results = home.searchFor(keyword);

        extentTest.info("Korak 3: Provjera broja rezultata");
        int count = results.getResultCount();
        Assert.assertEquals(count, 0,
                "Pretraga za '" + keyword + "' vratila je " + count
                + " rezultata, a očekivano je 0.");

        extentTest.info("Korak 4: Provjera poruke 'Nema rezultata'");
        Assert.assertTrue(results.isNoResultMessageDisplayed(),
                "Poruka 'Nema rezultata' nije prikazana za nepostojeći pojam.");

        String noResultMsg = results.getNoResultMessage();
        extentTest.info("Poruka: " + noResultMsg);
        log.info("TC009 PASS – poruka o nema rezultata prikazana: '{}'", noResultMsg);
    }
}
