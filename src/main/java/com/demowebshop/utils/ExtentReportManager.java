package com.demowebshop.utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * ExtentReportManager – generira interaktivni HTML izvještaj
 * o rezultatima testova (Extent Reports 5.x – Spark Reporter).
 *
 * Singleton za ExtentReports instancu, ThreadLocal za ExtentTest
 * kako bi paralelni testovi imali zasebne zapise.
 */

public class ExtentReportManager {

    private static final Logger log = LogManager.getLogger(ExtentReportManager.class);
    private static ExtentReports extent;
    private static final ThreadLocal<ExtentTest> testThread = new ThreadLocal<>();


    // Inicijalizacija izvještaja (poziva se jednom u BeforeSuite)

    public static synchronized ExtentReports getInstance() {
        if (extent == null) {
            String reportPath = ConfigReader.getInstance().getReportPath();
            ExtentSparkReporter sparkReporter = new ExtentSparkReporter(reportPath);

            sparkReporter.config().setTheme(Theme.DARK);
            sparkReporter.config().setDocumentTitle("DemoWebShop – Automatski testovi");
            sparkReporter.config().setReportName("Izvještaj o testiranju");
            sparkReporter.config().setEncoding("utf-8");

            extent = new ExtentReports();
            extent.attachReporter(sparkReporter);

            extent.setSystemInfo("Aplikacija",    "DemoWebShop Tricentis");
            extent.setSystemInfo("URL",           ConfigReader.getInstance().getBaseUrl());
            extent.setSystemInfo("Preglednik",    ConfigReader.getInstance().getBrowser());
            extent.setSystemInfo("Okruženje",     "Test");
            extent.setSystemInfo("Java verzija",  System.getProperty("java.version"));
            extent.setSystemInfo("OS",            System.getProperty("os.name"));

            log.info("Extent Reports inicijaliziran. Putanja: {}", reportPath);
        }
        return extent;
    }

    // Upravljanje ExtentTest instancama

    public static ExtentTest createTest(String testName, String description) {
        ExtentTest test = getInstance().createTest(testName, description);
        testThread.set(test);
        return test;
    }

    public static ExtentTest createTest(String testName) {
        return createTest(testName, "");
    }

    public static ExtentTest getTest() {
        return testThread.get();
    }

    public static void removeTest() {
        testThread.remove();
    }

    // Flush – zapisivanje izvještaja na disk

    public static synchronized void flush() {
        if (extent != null) {
            extent.flush();
            log.info("Extent Reports zapisan na disk.");
        }
    }
}
