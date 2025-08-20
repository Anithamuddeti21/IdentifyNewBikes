package com.cognizant.bikes.pages;

import java.util.Set;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.apache.log4j.Logger;
import com.cognizant.bikes.utils.WaitUtils;

/**
 * Page Object class for Login functionality
 */
public class LoginPage {
    
    private static final Logger logger = Logger.getLogger(LoginPage.class);
    private WebDriver driver;
    private String parentWindowHandle;
    
    // Page Elements
    @FindBy(xpath = "//div[@class='lgn-sc c-p txt-l pl-30 pr-30 googleSignIn']")
    private WebElement googleSignInButton;
    
    @FindBy(xpath = "//input[@type='email']")
    private WebElement emailInputField;
    
    @FindBy(xpath = "//span[@class='VfPpkd-vQzf8d' and text()='Next']")
    private WebElement nextButton;
    
    @FindBy(xpath = "//div[@class='o6cuMc Jj6Lae']")
    private WebElement errorMessage;
    
    @FindBy(xpath = "//div[contains(@class, 'LXRPh')]")
    private WebElement emailErrorMessage;
    
    /**
     * Constructor to initialize page elements
     * @param driver WebDriver instance
     */
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        this.parentWindowHandle = driver.getWindowHandle();
        logger.info("LoginPage initialized");
    }
    
    /**
     * Click on Google Sign In button
     */
    public void clickGoogleSignIn() {
        try {
            WaitUtils.waitForElementToBeClickable(googleSignInButton);
            googleSignInButton.click();
            logger.info("Clicked on Google Sign In button");
            switchToGoogleLoginWindow();
        } catch (Exception e) {
            logger.error("Failed to click Google Sign In button: " + e.getMessage());
            throw e;
        }
    }
    
    /**
     * Switch to Google login popup window
     */
    private void switchToGoogleLoginWindow() {
        try {
            // Wait for new window to open
            Thread.sleep(2000);
            Set<String> windowHandles = driver.getWindowHandles();
            
            for (String windowHandle : windowHandles) {
                if (!windowHandle.equals(parentWindowHandle)) {
                    driver.switchTo().window(windowHandle);
                    logger.info("Switched to Google login window");
                    return;
                }
            }
            
            logger.warn("No new window found for Google login");
        } catch (Exception e) {
            logger.error("Failed to switch to Google login window: " + e.getMessage());
        }
    }
    
    /**
     * Enter email address in the login form
     * @param email Email address to enter
     */
    public void enterEmail(String email) {
        try {
            WaitUtils.waitForElementToBeVisible(emailInputField);
            emailInputField.clear();
            emailInputField.sendKeys(email);
            logger.info("Entered email: " + email);
        } catch (Exception e) {
            logger.error("Failed to enter email: " + e.getMessage());
            throw e;
        }
    }
    
    /**
     * Click the Next button
     * @throws Exception 
     */
    public void clickNext() throws Exception {
        try {
            WaitUtils.waitForElementToBeClickable(nextButton);
            nextButton.click();
            logger.info("Clicked Next button");
            
            // Wait a moment for error message to appear
            Thread.sleep(2000);
        } catch (Exception e) {
            logger.error("Failed to click Next button: " + e.getMessage());
            throw e;
        }
    }
    
    /**
     * Get error message text
     * @return Error message text
     */
    public String getErrorMessage() {
        try {
            // Try to find different types of error messages
            if (isElementPresent(errorMessage)) {
                String error = errorMessage.getText().trim();
                logger.info("Found error message: " + error);
                return error;
            } else if (isElementPresent(emailErrorMessage)) {
                String error = emailErrorMessage.getText().trim();
                logger.info("Found email error message: " + error);
                return error;
            } else {
                logger.warn("No error message found");
                return "No error message displayed";
            }
        } catch (Exception e) {
            logger.error("Failed to get error message: " + e.getMessage());
            return "Error retrieving error message";
        }
    }
    
    /**
     * Check if element is present on the page
     * @param element WebElement to check
     * @return true if element is present
     */
    private boolean isElementPresent(WebElement element) {
        try {
            return element.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    /**
     * Switch back to parent window
     */
    public void switchToParentWindow() {
        try {
            driver.switchTo().window(parentWindowHandle);
            logger.info("Switched back to parent window");
        } catch (Exception e) {
            logger.error("Failed to switch to parent window: " + e.getMessage());
        }
    }
    
    /**
     * Perform complete invalid login test
     * @param invalidEmail Invalid email to test
     * @return Error message received
     */
    public String performInvalidLogin(String invalidEmail) {
        try {
            logger.info("Performing invalid login test with email: " + invalidEmail);
            enterEmail(invalidEmail);
            clickNext();
            String errorMsg = getErrorMessage();
            logger.info("Invalid login test completed. Error: " + errorMsg);
            return errorMsg;
        } catch (Exception e) {
            logger.error("Failed to perform invalid login test: " + e.getMessage());
            return "Login test failed: " + e.getMessage();
        }
    }
    
    /**
     * Close current window and switch back to parent
     */
    public void closeCurrentWindowAndSwitchToParent() {
        try {
            driver.close();
            switchToParentWindow();
            logger.info("Closed login window and switched to parent");
        } catch (Exception e) {
            logger.error("Failed to close window: " + e.getMessage());
        }
    }
} 