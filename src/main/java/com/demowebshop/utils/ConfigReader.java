package com.demowebshop.utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * ConfigReader – čita konfiguraciju iz config.properties.
 * Implementiran kao Singleton kako bi se datoteka učitala samo jednom.
 */
public class ConfigReader {

    private static final Logger log = LogManager.getLogger(ConfigReader.class);
    private static final String CONFIG_PATH = "src/test/resources/config.properties";
    private static ConfigReader instance;
    private final Properties properties;

    // Privatni konstruktor – učitava properties datoteku
    private ConfigReader() {
        properties = new Properties();
        try (InputStream input = new FileInputStream(CONFIG_PATH)) {
            properties.load(input);
            log.info("Konfiguracija uspješno učitana iz: {}", CONFIG_PATH);
        } catch (IOException e) {
            log.error("Nije moguće učitati konfiguraciju: {}", CONFIG_PATH, e);
            throw new RuntimeException("Greška pri čitanju config.properties", e);
        }
    }

    // Singleton getInstance :D
    public static synchronized ConfigReader getInstance() {
        if (instance == null) {
            instance = new ConfigReader();
        }
        return instance;
    }


    public String getProperty(String key) {
        String value = properties.getProperty(key);
        if (value == null) {
            log.warn("Ključ '{}' nije pronađen u konfiguraciji", key);
        }
        return value;
    }

    public String getBaseUrl()          { return getProperty("base.url"); }
    public String getBrowser()          { return getProperty("browser"); }
    public int    getImplicitWait()     { return Integer.parseInt(getProperty("implicit.wait")); }
    public int    getExplicitWait()     { return Integer.parseInt(getProperty("explicit.wait")); }
    public int    getPageLoadTimeout()  { return Integer.parseInt(getProperty("page.load.timeout")); }
    public String getValidEmail()       { return getProperty("valid.email"); }
    public String getValidPassword()    { return getProperty("valid.password"); }
    public String getInvalidPassword()  { return getProperty("invalid.password"); }
    public String getValidSearchKw()    { return getProperty("search.keyword.valid"); }
    public String getInvalidSearchKw()  { return getProperty("search.keyword.invalid"); }
    public String getProductUrl()       { return getProperty("product.url"); }
    public String getScreenshotPath()   { return getProperty("screenshot.path"); }
    public String getReportPath()       { return getProperty("report.path"); }
}
