package com.demowebshop.tests;

import com.demowebshop.pages.RegisterPage;
import com.demowebshop.utils.ExtentReportManager;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * RegisterTest – TC005
 *
 * TC005 – Validacija registracijskog obrasca bez obaveznih polja
 *
 * Napomena: Testovi koji zahtijevaju stvaranje novog korisnika
 *           mogu se dodati uz generiranje nasumičnog email-a
 *           (npr. UUID + @mailinator.com) kako bi se izbjegla
 *           greška "email već postoji".
 */
public class RegisterTest extends BaseTest {

    /**
     * TC005 – Registracija bez unosa podataka prikazuje validacijske greške.
     *
     * Koraci     : 1. Otvori /register
     *              2. Ostavi sva polja prazna
     *              3. Klikni Register
     * Očekivano  : Validacijske greške prikazane, stranica ostaje /register
     */
    @Test(priority = 5,
          description = "TC005 – Registracija s praznim formularom")
    public void testRegisterWithEmptyForm() {
        extentTest = ExtentReportManager.createTest(
                "TC005 – Prazni registracijski obrazac",
                "Prazni obrazac ne smije biti prihvaćen");

        extentTest.info("Korak 1: Otvaranje /register stranice");
        RegisterPage register = registerPage().open(config.getBaseUrl());

        extentTest.info("Korak 2: Klik na Register bez unosa podataka");
        register.clickRegisterButton();

        extentTest.info("Korak 3: Provjera validacijskih grešaka");
        Assert.assertTrue(register.isOnRegisterPage(),
                "Sustav je preusmjerio s /register iako podaci nisu uneseni.");

        Assert.assertTrue(register.isFieldErrorDisplayed()
                          || register.isErrorSummaryDisplayed(),
                "Nema validacijskih grešaka za prazan obrazac.");

        log.info("TC005 PASS – validacijske greške prikazane za prazan obrazac");
    }

    /**
     * TC005b – Registracija s nepodudarnim lozinkama.
     *
     * Koraci     : 1. Otvori /register
     *              2. Popuni sva polja s valjanim podacima
     *              3. Unesi različite lozinke u Password i ConfirmPassword
     *              4. Klikni Register
     * Očekivano  : Greška o nepodudarnosti lozinki
     */
    @Test(priority = 6,
          description = "TC005b – Registracija s nepodudarnim lozinkama")
    public void testRegisterWithMismatchedPasswords() {
        extentTest = ExtentReportManager.createTest(
                "TC005b – Nepodudarnost lozinki",
                "Registracija s različitim lozinkama mora biti odbijena");

        extentTest.info("Korak 1: Otvaranje /register stranice");
        RegisterPage register = registerPage().open(config.getBaseUrl());

        extentTest.info("Korak 2: Unos podataka s nepodudarnim lozinkama");
        register.enterFirstName("Test")
                .enterLastName("Korisnik")
                .enterEmail("mismatch_" + System.currentTimeMillis() + "@mailinator.com")
                .enterPassword("ValidPass123!")
                .enterConfirmPassword("DifferentPass999!")
                .clickRegisterButton();

        extentTest.info("Korak 3: Provjera greške");
        Assert.assertTrue(register.isOnRegisterPage(),
                "Sustav je preusmjerio s /register uz nepodudarajuće lozinke.");

        Assert.assertTrue(register.isFieldErrorDisplayed()
                          || register.isErrorSummaryDisplayed(),
                "Nema greške za nepodudarajuće lozinke.");

        log.info("TC005b PASS – greška prikazana za nepodudarajuće lozinke");
    }
}
