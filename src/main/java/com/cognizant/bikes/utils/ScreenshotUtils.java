package com.cognizant.bikes.utils;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.apache.log4j.Logger;

/**
 * Utility class for capturing and managing screenshots
 */
public class ScreenshotUtils {
    
    private static final Logger logger = Logger.getLogger(ScreenshotUtils.class);
    
    /**
     * Capture screenshot and save to specified path
     * @param driver WebDriver instance
     * @param testName Name of the test for screenshot naming
     * @return Screenshot file path
     */
    public static String captureScreenshot(WebDriver driver, String testName) {
        try {
            if (driver == null) {
                logger.error("Driver is null - cannot capture screenshot");
                return null;
            }
            
            String timeStamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
            String fileName = testName + "_" + timeStamp + ".png";
            
            // Use absolute path for better reliability on Windows
            String screenshotDir = System.getProperty("user.dir") + File.separator + "screenshots" + File.separator;
            String screenshotPath = screenshotDir + fileName;
            
            logger.info("Attempting to capture screenshot: " + screenshotPath);
            
            // Create screenshots directory if it doesn't exist
            File screenDir = new File(screenshotDir);
            if (!screenDir.exists()) {
                boolean created = screenDir.mkdirs();
                logger.info("Screenshot directory created: " + created + " at " + screenDir.getAbsolutePath());
            }
            
            // Check if driver supports screenshot capability
            if (!(driver instanceof TakesScreenshot)) {
                logger.error("Driver does not support TakesScreenshot interface");
                return null;
            }
            
            TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
            File sourceFile = takesScreenshot.getScreenshotAs(OutputType.FILE);
            File destinationFile = new File(screenshotPath);
            
            logger.info("Source file: " + sourceFile.getAbsolutePath());
            logger.info("Destination file: " + destinationFile.getAbsolutePath());
            
            FileUtils.copyFile(sourceFile, destinationFile);
            
            // Verify file was created
            if (destinationFile.exists() && destinationFile.length() > 0) {
                logger.info("Screenshot captured successfully: " + screenshotPath + " (Size: " + destinationFile.length() + " bytes)");
            } else {
                logger.error("Screenshot file was not created or is empty: " + screenshotPath);
            }
            
            return screenshotPath;
        } catch (Exception e) {
            logger.error("Failed to capture screenshot: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }
    
    /**
     * Capture screenshot with default naming convention
     * @param driver WebDriver instance
     * @return Screenshot file path
     */
    public static String captureScreenshot(WebDriver driver) {
        return captureScreenshot(driver, "screenshot");
    }
    
    /**
     * Capture screenshot for failed test
     * @param driver WebDriver instance
     * @param testMethodName Test method name
     * @return Screenshot file path
     */
    public static String captureFailureScreenshot(WebDriver driver, String testMethodName) {
        return captureScreenshot(driver, "FAILED_" + testMethodName);
    }
    
    /**
     * Get absolute path for screenshot
     * @param relativePath Relative screenshot path
     * @return Absolute path
     */
    public static String getAbsoluteScreenshotPath(String relativePath) {
        return System.getProperty("user.dir") + File.separator + relativePath;
    }
} 