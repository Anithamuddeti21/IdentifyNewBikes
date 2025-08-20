package com.cognizant.bikes.base;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.apache.log4j.Logger;
import org.apache.log4j.BasicConfigurator;
import io.github.bonigarcia.wdm.WebDriverManager;
import com.cognizant.bikes.config.ConfigReader;
import com.cognizant.bikes.utils.WaitUtils;
import com.cognizant.bikes.utils.ScreenshotUtils;

/**
 * Base test class containing common setup and teardown methods
 */
public class BaseTest {
    
    protected static final Logger logger = Logger.getLogger(BaseTest.class);
    protected static WebDriver driver;
    protected static String testName;
    
    /**
     * Setup driver and browser configuration
     */
    @BeforeClass
    public void setupClass() {
        // Initialize log4j if not already configured
        if (!Logger.getRootLogger().getAllAppenders().hasMoreElements()) {
            BasicConfigurator.configure();
        }
        
        System.out.println("=== Test Suite Setup Started ===");
        logger.info("=== Test Suite Setup Started ===");
        
        try {
            initializeDriver();
            configureDriver();
            WaitUtils.initWait(driver);
            System.out.println("=== Test Suite Setup Completed ===");
            logger.info("=== Test Suite Setup Completed ===");
        } catch (Exception e) {
            System.err.println("Failed to setup test suite: " + e.getMessage());
            logger.error("Failed to setup test suite: " + e.getMessage());
            throw e;
        }
    }
    
    /**
     * Setup before each test method
     */
    @BeforeMethod
    public void setupMethod(java.lang.reflect.Method method) {
        testName = method.getName();
        logger.info("Starting test: " + testName);
        navigateToBaseUrl();
    }
    
    /**
     * Cleanup after each test method
     */
    @AfterMethod
    public void tearDownMethod(org.testng.ITestResult result) {
        if (result.getStatus() == org.testng.ITestResult.FAILURE) {
            logger.error("Test failed: " + testName);
            if (ConfigReader.getProperty("screenshot.on.failure").equals("true")) {
                String screenshotPath = ScreenshotUtils.captureFailureScreenshot(driver, testName);
                logger.info("Failure screenshot captured: " + screenshotPath);
            }
        } else if (result.getStatus() == org.testng.ITestResult.SUCCESS) {
            logger.info("Test passed: " + testName);
        } else if (result.getStatus() == org.testng.ITestResult.SKIP) {
            logger.warn("Test skipped: " + testName);
        }
    }
    
    /**
     * Cleanup driver and close browser
     */
    @AfterClass
    public void tearDownClass() {
        logger.info("=== Test Suite Teardown Started ===");
        if (driver != null) {
            driver.quit();
            logger.info("Browser closed successfully");
        }
        logger.info("=== Test Suite Teardown Completed ===");
    }
    
    /**
     * Initialize WebDriver based on configuration
     */
    private void initializeDriver() {
        String browser = ConfigReader.getBrowser().toLowerCase();
        logger.info("Initializing driver for browser: " + browser);
        
        switch (browser) {
            case "chrome":
                WebDriverManager.chromedriver().setup();
                ChromeOptions chromeOptions = new ChromeOptions();
                if (ConfigReader.isHeadless()) {
                    chromeOptions.addArguments("--headless");
                    logger.info("Running Chrome in headless mode");
                }
                chromeOptions.addArguments("--disable-blink-features=AutomationControlled");
                chromeOptions.addArguments("--disable-extensions");
                chromeOptions.addArguments("--no-sandbox");
                chromeOptions.addArguments("--disable-dev-shm-usage");
                driver = new ChromeDriver(chromeOptions);
                break;
                
            case "firefox":
                WebDriverManager.firefoxdriver().setup();
                driver = new FirefoxDriver();
                break;
                
            case "edge":
                WebDriverManager.edgedriver().setup();
                driver = new EdgeDriver();
                break;
                
            default:
                logger.error("Unsupported browser: " + browser);
                throw new RuntimeException("Browser '" + browser + "' is not supported");
        }
        
        logger.info("Driver initialized successfully: " + driver.getClass().getSimpleName());
    }
    
    /**
     * Configure driver settings
     */
    private void configureDriver() {
        // Set timeouts
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(ConfigReader.getImplicitWait()));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(ConfigReader.getPageLoadTimeout()));
        
        // Maximize window
        driver.manage().window().maximize();
        
        logger.info("Driver configured with implicit wait: " + ConfigReader.getImplicitWait() + 
                   " seconds, page load timeout: " + ConfigReader.getPageLoadTimeout() + " seconds");
    }
    
    /**
     * Navigate to base URL
     */
    private void navigateToBaseUrl() {
        String baseUrl = ConfigReader.getBaseUrl();
        logger.info("Navigating to base URL: " + baseUrl);
        driver.get(baseUrl);
        
        // Wait for page to load and verify title
        try {
            WaitUtils.waitForTitleToContain("ZigWheels");
            logger.info("Successfully navigated to ZigWheels homepage");
        } catch (Exception e) {
            logger.warn("Title verification failed, but continuing with test");
        }
    }
    
    /**
     * Get current WebDriver instance
     * @return WebDriver instance
     */
    public static WebDriver getDriver() {
        return driver;
    }
    
    /**
     * Get current test name
     * @return Test name
     */
    public static String getTestName() {
        return testName;
    }
} 