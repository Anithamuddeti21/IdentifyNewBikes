package com.cognizant.bikes.config;

import java.io.InputStream;
import java.io.IOException;
import java.util.Properties;
import org.apache.log4j.Logger;

/**
 * Utility class for reading configuration properties from config.properties file
 */
public class ConfigReader {
    
    private static final Logger logger = Logger.getLogger(ConfigReader.class);
    private static Properties properties;
    
    static {
        loadProperties();
    }
    
    /**
     * Load properties from the configuration file
     */
    private static void loadProperties() {
        try {
            properties = new Properties();
            
            // Try to load from classpath first (test/resources)
            InputStream inputStream = ConfigReader.class.getClassLoader()
                .getResourceAsStream("config/config.properties");
            
            if (inputStream == null) {
                // Fallback: try direct path
                inputStream = ConfigReader.class.getClassLoader()
                    .getResourceAsStream("config.properties");
            }
            
            if (inputStream == null) {
                logger.error("Configuration file not found in classpath");
                // Create default properties
                setDefaultProperties();
                return;
            }
            
            properties.load(inputStream);
            inputStream.close();
            logger.info("Configuration properties loaded successfully from classpath");
            
        } catch (IOException e) {
            logger.error("Failed to load configuration properties: " + e.getMessage());
            setDefaultProperties();
        }
    }
    
    /**
     * Set default properties if config file is not found
     */
    private static void setDefaultProperties() {
        properties.setProperty("browser", "chrome");
        properties.setProperty("headless", "false");
        properties.setProperty("base.url", "https://www.zigwheels.com/");
        properties.setProperty("implicit.wait", "10");
        properties.setProperty("explicit.wait", "20");
        properties.setProperty("page.load.timeout", "30");
        properties.setProperty("test.manufacturer", "Honda");
        properties.setProperty("test.max.price", "400000");
        properties.setProperty("test.city", "Chennai");
        properties.setProperty("invalid.email", "hackthonbatch2@@gmail.com");
        properties.setProperty("screenshot.path", "screenshots/");
        properties.setProperty("screenshot.on.failure", "true");
        properties.setProperty("report.path", "reports/");
        properties.setProperty("report.title", "Identify New Bikes Test Report");
        properties.setProperty("report.name", "ZigWheels Automation Testing");
        properties.setProperty("report.auto.open", "true");
        properties.setProperty("bikes.output.file", "HondaBikes.xlsx");
        properties.setProperty("cars.output.file", "ChennaiCars.xlsx");
        
        logger.info("Default configuration properties loaded");
    }
    
    /**
     * Get property value by key
     * @param key Property key
     * @return Property value
     */
    public static String getProperty(String key) {
        String value = properties.getProperty(key);
        if (value == null) {
            logger.warn("Property not found for key: " + key);
        }
        return value;
    }

    /**
     * Get property value by key with a default value
     * @param key Property key
     * @param defaultValue Default value to return if key not found
     * @return Property value or default value
     */
    public static String getProperty(String key, String defaultValue) {
        String value = properties.getProperty(key);
        if (value == null) {
            logger.warn("Property not found for key: " + key + ", using default: " + defaultValue);
            return defaultValue;
        }
        return value;
    }
    
    /**
     * Get browser name from configuration
     * @return Browser name
     */
    public static String getBrowser() {
        return getProperty("browser");
    }
    
    /**
     * Get base URL from configuration
     * @return Base URL
     */
    public static String getBaseUrl() {
        return getProperty("base.url");
    }
    
    /**
     * Get implicit wait time from configuration
     * @return Implicit wait time in seconds
     */
    public static int getImplicitWait() {
        return Integer.parseInt(getProperty("implicit.wait"));
    }
    
    /**
     * Get explicit wait time from configuration
     * @return Explicit wait time in seconds
     */
    public static int getExplicitWait() {
        return Integer.parseInt(getProperty("explicit.wait"));
    }
    
    /**
     * Get page load timeout from configuration
     * @return Page load timeout in seconds
     */
    public static int getPageLoadTimeout() {
        return Integer.parseInt(getProperty("page.load.timeout"));
    }
    
    /**
     * Check if headless mode is enabled
     * @return true if headless mode is enabled
     */
    public static boolean isHeadless() {
        return Boolean.parseBoolean(getProperty("headless"));
    }
    
    /**
     * Get test manufacturer name
     * @return Manufacturer name
     */
    public static String getManufacturer() {
        return getProperty("test.manufacturer");
    }
    
    /**
     * Get maximum price for bike filtering
     * @return Maximum price
     */
    public static int getMaxPrice() {
        return Integer.parseInt(getProperty("test.max.price"));
    }
    
    /**
     * Get test city name
     * @return City name
     */
    public static String getCity() {
        return getProperty("test.city");
    }
    
    /**
     * Get invalid email for login testing
     * @return Invalid email
     */
    public static String getInvalidEmail() {
        return getProperty("invalid.email");
    }

    /**
     * Get report auto-open setting
     * @return true if reports should auto-open, false otherwise
     */
    public static boolean isReportAutoOpen() {
        String autoOpen = getProperty("report.auto.open");
        return autoOpen != null ? Boolean.parseBoolean(autoOpen) : true; // Default to true
    }
    
    /**
     * Get report path
     * @return report directory path
     */
    public static String getReportPath() {
        return getProperty("report.path", "reports/");
    }
} 