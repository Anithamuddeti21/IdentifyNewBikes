package com.cognizant.bikes.utils;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.By;
import org.apache.log4j.Logger;
import com.cognizant.bikes.config.ConfigReader;

/**
 * Utility class for implementing various wait strategies
 */
public class WaitUtils {
    
    private static final Logger logger = Logger.getLogger(WaitUtils.class);
    private static WebDriverWait wait;
    
    /**
     * Initialize WebDriverWait with the driver
     * @param driver WebDriver instance
     */
    public static void initWait(WebDriver driver) {
        wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getExplicitWait()));
        logger.info("WebDriverWait initialized with timeout: " + ConfigReader.getExplicitWait() + " seconds");
    }
    
    /**
     * Wait for element to be clickable
     * @param element WebElement to wait for
     * @return WebElement when clickable
     */
    public static WebElement waitForElementToBeClickable(WebElement element) {
        logger.debug("Waiting for element to be clickable");
        return wait.until(ExpectedConditions.elementToBeClickable(element));
    }
    
    /**
     * Wait for element to be clickable by locator
     * @param locator By locator
     * @return WebElement when clickable
     */
    public static WebElement waitForElementToBeClickable(By locator) {
        logger.debug("Waiting for element to be clickable: " + locator.toString());
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }
    
    /**
     * Wait for element to be visible
     * @param element WebElement to wait for
     * @return WebElement when visible
     */
    public static WebElement waitForElementToBeVisible(WebElement element) {
        logger.debug("Waiting for element to be visible");
        return wait.until(ExpectedConditions.visibilityOf(element));
    }
    
    /**
     * Wait for element to be visible by locator
     * @param locator By locator
     * @return WebElement when visible
     */
    public static WebElement waitForElementToBeVisible(By locator) {
        logger.debug("Waiting for element to be visible: " + locator.toString());
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }
    
    /**
     * Wait for element to be present in DOM
     * @param locator By locator
     * @return WebElement when present
     */
    public static WebElement waitForElementToBePresent(By locator) {
        logger.debug("Waiting for element to be present: " + locator.toString());
        return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
    }
    
    /**
     * Wait for text to be present in element
     * @param element WebElement
     * @param text Expected text
     * @return true when text is present
     */
    public static boolean waitForTextToBePresentInElement(WebElement element, String text) {
        logger.debug("Waiting for text '" + text + "' to be present in element");
        return wait.until(ExpectedConditions.textToBePresentInElement(element, text));
    }
    
    /**
     * Wait for page title to contain text
     * @param title Expected title text
     * @return true when title contains text
     */
    public static boolean waitForTitleToContain(String title) {
        logger.debug("Waiting for page title to contain: " + title);
        return wait.until(ExpectedConditions.titleContains(title));
    }
    
    /**
     * Wait for element to be invisible
     * @param locator By locator
     * @return true when element is invisible
     */
    public static boolean waitForElementToBeInvisible(By locator) {
        logger.debug("Waiting for element to be invisible: " + locator.toString());
        return wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }
    
    /**
     * Custom wait method with specific timeout
     * @param driver WebDriver instance
     * @param timeout Timeout in seconds
     * @param locator By locator
     * @return WebElement when clickable
     */
    public static WebElement waitForElementWithCustomTimeout(WebDriver driver, int timeout, By locator) {
        WebDriverWait customWait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
        logger.debug("Waiting for element with custom timeout " + timeout + " seconds: " + locator.toString());
        return customWait.until(ExpectedConditions.elementToBeClickable(locator));
    }
} 