package com.cognizant.bikes.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.apache.log4j.Logger;
import com.cognizant.bikes.utils.WaitUtils;

/**
 * Page Object class for ZigWheels Homepage
 */
public class HomePage {
    
    private static final Logger logger = Logger.getLogger(HomePage.class);
    private WebDriver driver;
    
    // Page Elements
    @FindBy(xpath = "//a[@title='New Bikes']")
    private WebElement newBikesLink;
    
    @FindBy(xpath = "//div[@id='forum_login_title_lg']")
    private WebElement loginButton;
    
    @FindBy(xpath = "//span[@class='c-p icon-down-arrow']")
    private WebElement moreOptionsDropdown;
    
    @FindBy(xpath = "//a[@title='Used Cars']")
    private WebElement usedCarsLink;
    
    /**
     * Constructor to initialize page elements
     * @param driver WebDriver instance
     */
    public HomePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        logger.info("HomePage initialized");
    }
    
    /**
     * Click on New Bikes link
     */
    public void clickNewBikes() {
        try {
            WaitUtils.waitForElementToBeClickable(newBikesLink);
            newBikesLink.click();
            logger.info("Clicked on New Bikes link");
        } catch (Exception e) {
            logger.error("Failed to click New Bikes link: " + e.getMessage());
            throw e;
        }
    }
    
    /**
     * Click on Login button
     */
    public void clickLogin() {
        try {
            WaitUtils.waitForElementToBeClickable(loginButton);
            loginButton.click();
            logger.info("Clicked on Login button");
        } catch (Exception e) {
            logger.error("Failed to click Login button: " + e.getMessage());
            throw e;
        }
    }
    
    /**
     * Click on More Options dropdown
     */
    public void clickMoreOptions() {
        try {
            WaitUtils.waitForElementToBeClickable(moreOptionsDropdown);
            moreOptionsDropdown.click();
            logger.info("Clicked on More Options dropdown");
        } catch (Exception e) {
            logger.error("Failed to click More Options dropdown: " + e.getMessage());
            throw e;
        }
    }
    
    /**
     * Click on Used Cars link
     */
    public void clickUsedCars() {
        try {
            WaitUtils.waitForElementToBeClickable(usedCarsLink);
            usedCarsLink.click();
            logger.info("Clicked on Used Cars link");
        } catch (Exception e) {
            logger.error("Failed to click Used Cars link: " + e.getMessage());
            throw e;
        }
    }
    
    /**
     * Verify if page is loaded by checking page title
     * @return true if page is loaded correctly
     */
    public boolean isPageLoaded() {
        try {
            return WaitUtils.waitForTitleToContain("ZigWheels");
        } catch (Exception e) {
            logger.error("Page not loaded properly: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Get page title
     * @return Page title
     */
    public String getPageTitle() {
        String title = driver.getTitle();
        logger.info("Page title: " + title);
        return title;
    }
} 