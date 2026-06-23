package com.demowebshop.utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * ScreenshotUtil – snima screenshot pri neuspjehu testa
 * i vraća Base64 zapis za umetanje u Extent Report.
 */
public class ScreenshotUtil {

    private static final Logger log = LogManager.getLogger(ScreenshotUtil.class);
    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss");


    /**
     * Sprema screenshot kao PNG datoteku i vraća putanju.
     *
     * @param driver      WebDriver instanca
     * @param testName    naziv testa (za ime datoteke)
     * @return apsolutna putanja do snimljene slike, ili null u slučaju greške
     */

    public static String captureScreenshot(WebDriver driver, String testName) {
        try {
            String dirPath = ConfigReader.getInstance().getScreenshotPath();
            Files.createDirectories(Paths.get(dirPath));

            String timestamp = LocalDateTime.now().format(FORMATTER);
            String safeName  = testName.replaceAll("[^a-zA-Z0-9_\\-]", "_");
            String filePath  = dirPath + safeName + "_" + timestamp + ".png";

            File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Files.copy(screenshot.toPath(), Paths.get(filePath));

            log.info("Screenshot snimljen: {}", filePath);
            return new File(filePath).getAbsolutePath();

        } catch (IOException e) {
            log.error("Greška pri snimanju screenshota: {}", e.getMessage());
            return null;
        }
    }

    /**
     * Vraća Base64 zapis screenshota (za inline prikaz u Extent Reports).
     */
    public static String captureBase64(WebDriver driver) {
        try {
            return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BASE64);
        } catch (Exception e) {
            log.error("Greška pri Base64 screenshotu: {}", e.getMessage());
            return "";
        }
    }
}
