package com.demowebshop.tests;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
import com.demowebshop.pages.*;
import com.demowebshop.utils.ConfigReader;
import com.demowebshop.utils.DriverManager;
import com.demowebshop.utils.ExtentReportManager;
import com.demowebshop.utils.ScreenshotUtil;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.*;

/**
 * BaseTest – apstraktna osnovna klasa svih testnih klasa.
 *
 * Odgovornosti:
 *  - Inicijalizacija i gašenje WebDrivera (@Before/@AfterMethod)
 *  - Postavljanje Extent Reporta (@Before/@AfterSuite)
 *  - Snimanje screenshota pri neuspjehu (@AfterMethod)
 *  - Metode za kreiranje Page Object instanci
 *  - Zajednički pristup ConfigReaderu
 */
public abstract class BaseTest {

    protected static final Logger log = LogManager.getLogger(BaseTest.class);
    protected static final ConfigReader config = ConfigReader.getInstance();

    protected WebDriver driver;
    protected ExtentTest extentTest;


    @BeforeSuite
    public void initReport() {
        ExtentReportManager.getInstance();
        log.info("===== Početak testne svite =====");
    }

    @AfterSuite
    public void flushReport() {
        ExtentReportManager.flush();
        log.info("===== Kraj testne svite – izvještaj generiran =====");
    }


    /**
     * @param browser – prima iz testng.xml parametra;
     *                  nadjačano JVM property-em -Dbrowser=...
     */
    @BeforeMethod
    @Parameters("browser")
    public void setUp(@Optional("chrome") String browser) {
        DriverManager.initDriver(browser);
        driver = DriverManager.getDriver();
        log.info("WebDriver inicijaliziran za: {}", browser);
    }

    @AfterMethod
    public void tearDown(ITestResult result) {
        if (result.getStatus() == ITestResult.FAILURE) {
            log.error("Test NEUSPJEŠAN: {}", result.getName());

            if (extentTest != null) {
                String base64 = ScreenshotUtil.captureBase64(driver);
                try {
                    extentTest.fail("Test neuspješan",
                            MediaEntityBuilder.createScreenCaptureFromBase64String(base64).build());
                    extentTest.fail(result.getThrowable());
                } catch (Exception e) {
                    log.error("Greška pri dodavanju screenshota u report", e);
                    extentTest.fail(result.getThrowable());
                }
            }

            ScreenshotUtil.captureScreenshot(driver, result.getName());

        } else if (result.getStatus() == ITestResult.SUCCESS && extentTest != null) {
            extentTest.log(Status.PASS, "Test uspješno prošao ✓");
        } else if (result.getStatus() == ITestResult.SKIP && extentTest != null) {
            extentTest.log(Status.SKIP, "Test preskočen");
        }

        DriverManager.quitDriver();
        log.info("WebDriver zatvoren nakon testa: {}", result.getName());
    }


    protected HomePage homePage() {
        return new HomePage(driver);
    }

    protected LoginPage loginPage() {
        return new LoginPage(driver);
    }

    protected RegisterPage registerPage() {
        return new RegisterPage(driver);
    }

    protected SearchResultsPage searchResultsPage() {
        return new SearchResultsPage(driver);
    }

    protected ProductPage productPage() {
        return new ProductPage(driver);
    }

    protected CartPage cartPage() {
        return new CartPage(driver);
    }


    protected void openApp() {
        driver.get(config.getBaseUrl());
        log.info("Aplikacija otvorena: {}", config.getBaseUrl());
    }

    protected void loginWithValidCredentials() {
        loginPage()
            .open(config.getBaseUrl())
            .loginWith(config.getValidEmail(), config.getValidPassword());
        log.info("Prijava s valjanim vrijednostima završena");
    }
}
