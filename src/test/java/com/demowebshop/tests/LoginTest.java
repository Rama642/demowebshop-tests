package com.demowebshop.tests;

import com.demowebshop.pages.HomePage;
import com.demowebshop.pages.LoginPage;
import com.demowebshop.pages.RegisterPage;
import com.demowebshop.utils.ExtentReportManager;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * LoginTest – TC001 do TC004
 *
 * Pokriva sve scenarije prijave na demowebshop.tricentis.com:
 *  TC001 – uspješna prijava s valjanim podacima
 *  TC002 – neuspješna prijava s krivom lozinkom
 *  TC003 – neuspješna prijava s praznim email poljem
 *  TC004 – odjava nakon uspješne prijave
 */
public class LoginTest extends BaseTest {

    // TC001 – Uspješna prijava

    /**
     * TC001 – Valjani korisnik se može prijaviti.
     *
     * Preduvjeti : korisnik je prethodno registriran (config.properties)
     * Koraci     : 1. Otvori /login
     *              2. Unesi valjani email i lozinku
     *              3. Klikni Login
     * Očekivano  : Preusmjeravanje na home, vidljiv account link u headeru
     */
    @Test(priority = 1,
          description = "TC001 – Ispravna prijava - cvaljanja")
    public void testValidLogin() {
        extentTest = ExtentReportManager.createTest(
                "TC001 – Valjana prijava",
                "Korisnik se prijavljuje s ispravnim email-om i lozinkom");

        extentTest.info("Korak 1: Otvaranje /login stranice");
        LoginPage login = loginPage().open(config.getBaseUrl());

        extentTest.info("Korak 2: Unos valjanog email-a i lozinke");
        HomePage home = login.loginWith(config.getValidEmail(), config.getValidPassword());

        extentTest.info("Korak 3: Provjera uspješne prijave");
        Assert.assertTrue(home.isLoggedIn(),
                "Korisnik NIJE prijavljen – account link nije vidljiv u headeru.");

        log.info("TC001 PASS – korisnik uspješno prijavljen");
    }

    // TC002 – Kriva lozinka

    /**
     * TC002 – Prijava s krivom lozinkom prikazuje poruku greške.
     *
     * Koraci     : 1. Otvori /login
     *              2. Unesi valjani email, kriva lozinka
     *              3. Klikni Login
     * Očekivano  : Poruka greške vidljiva, ostajemo na /login
     */
    @Test(priority = 2,
          description = "TC002 – Prijava s nevaljalom lozinkom")
    public void testLoginWithInvalidPassword() {
        extentTest = ExtentReportManager.createTest(
                "TC002 – Nevaljala lozinka",
                "Sustav prikazuje grešku kad je lozinka pogrešna");

        extentTest.info("Korak 1: Otvaranje /login stranice");
        LoginPage login = loginPage().open(config.getBaseUrl());

        extentTest.info("Korak 2: Unos valjanog email-a i krive lozinke");
        login.enterEmail(config.getValidEmail())
             .enterPassword(config.getInvalidPassword())
             .clickLoginButton();

        extentTest.info("Korak 3: Provjera poruke greške");
        Assert.assertTrue(login.isErrorDisplayed(),
                "Poruka greške NIJE prikazana za krivu lozinku.");

        Assert.assertTrue(login.isOnLoginPage(),
                "Korisnik je preusmjeren s /login stranice iako su podaci neispravni.");

        String errorMsg = login.getErrorMessage();
        Assert.assertFalse(errorMsg.isEmpty(),
                "Tekst poruke greške je prazan.");

        extentTest.info("Poruka greške: " + errorMsg);
        log.info("TC002 PASS – greška prikazana za krivu lozinku: '{}'", errorMsg);
    }

    // TC003 – Prazno email polje

    /**
     * TC003 – Predaja obrasca bez email-a prikazuje validacijsku grešku.
     *
     * Koraci     : 1. Otvori /login
     *              2. Ostavi email praznim, unesi lozinku
     *              3. Klikni Login
     * Očekivano  : Validacijska greška ili ostanak na /login
     */
    @Test(priority = 3,
          description = "TC003 – Prijava s praznim email poljem")
    public void testLoginWithEmptyEmail() {
        extentTest = ExtentReportManager.createTest(
                "TC003 – Prazno email polje",
                "Sustav odbija prijavu bez email-a");

        extentTest.info("Korak 1: Otvaranje /login stranice");
        LoginPage login = loginPage().open(config.getBaseUrl());

        extentTest.info("Korak 2: Ostavljanje email polja praznim, unos lozinke");
        login.enterPassword(config.getValidPassword())
             .clickLoginButton();

        extentTest.info("Korak 3: Provjera ostajanja na /login ili prikaza greške");
        boolean staysOnLogin = login.isOnLoginPage();
        boolean showsError   = login.isErrorDisplayed();

        Assert.assertTrue(staysOnLogin || showsError,
                "Sustav je prihvatio prazno email polje bez greške.");

        log.info("TC003 PASS – prazno email polje nije prihvaćeno (ostaje na login: {}, "
                + "greška prikazana: {})", staysOnLogin, showsError);
    }

    // TC004 – Odjava

    /**
     * TC004 – Korisnik se može odjaviti.
     *
     * Koraci     : 1. Prijavi se s valjanim podacima
     *              2. Klikni Logout
     * Očekivano  : Login i Register linkovi opet vidljivi
     */
    @Test(priority = 4,
          description = "TC004 – Odjava s računa")
    public void testLogout() {
        extentTest = ExtentReportManager.createTest(
                "TC004 – Odjava",
                "Korisnik se odjavljzuje i vrača se u anonimno stanje");

        extentTest.info("Korak 1: Prijava s valjanim podacima");

        LoginPage login = loginPage().open(config.getBaseUrl());
        HomePage home   = login.loginWith(config.getValidEmail(), config.getValidPassword());

        Assert.assertTrue(home.isLoggedIn(), "Preduvjet: prijava nije uspjela.");

        extentTest.info("Korak 2: Odjava");
        home.logout();

        extentTest.info("Korak 3: Provjera anonimnog stanja");
        Assert.assertTrue(home.isLoginLinkVisible(),
                "Login link NIJE vidljiv nakon odjave.");
        Assert.assertTrue(home.isRegisterLinkVisible(),
                "Register link NIJE vidljiv nakon odjave.");

        log.info("TC004 PASS – odjava uspješna");
    }
}
