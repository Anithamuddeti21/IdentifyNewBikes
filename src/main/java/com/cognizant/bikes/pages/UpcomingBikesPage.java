package com.cognizant.bikes.pages;

import java.util.List;
import java.util.ArrayList;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.interactions.Actions;
import org.apache.log4j.Logger;
import com.cognizant.bikes.utils.WaitUtils;

/**
 * Page Object class for Upcoming Bikes page
 */
public class UpcomingBikesPage {
    
    private static final Logger logger = Logger.getLogger(UpcomingBikesPage.class);
    private Actions actions;
    
    // Page Elements
    @FindBy(xpath = "//li[text()='Upcoming']")
    private WebElement upcomingTab;
    
    @FindBy(xpath = "//a[@title='All Upcoming Bikes']")
    private WebElement allUpcomingBikesLink;
    
    @FindBy(xpath = "//a[text()='Honda']")
    private WebElement hondaBrandLink;
    
    @FindBy(xpath = "//div[@class='p-15 pt-10 mke-ryt rel']/a")
    private List<WebElement> bikeNameElements;
    
    @FindBy(xpath = "//div[@class='b fnt-15']")
    private List<WebElement> priceElements;
    
    @FindBy(xpath = "//div[@class='clr-try fnt-14']")
    private List<WebElement> dateElements;
    
    @FindBy(xpath = "//div[@class='gsc_thin_scroll']/ul/li")
    private List<WebElement> brandElements;
	/**
     * Constructor to initialize page elements
     * @param driver WebDriver instance
     */
    public UpcomingBikesPage(WebDriver driver) {
        this.actions = new Actions(driver);
        PageFactory.initElements(driver, this);
        logger.info("UpcomingBikesPage initialized");
    }
    
    /**
     * Click on Upcoming tab
     */
    public void clickUpcomingTab() {
        try {
            WaitUtils.waitForElementToBeClickable(upcomingTab);
            upcomingTab.click();
            logger.info("Clicked on Upcoming tab");
        } catch (Exception e) {
            logger.error("Failed to click Upcoming tab: " + e.getMessage());
            throw e;
        }
    }
    
    /**
     * Click on All Upcoming Bikes link
     */
    public void clickAllUpcomingBikes() {
        try {
            WaitUtils.waitForElementToBeClickable(allUpcomingBikesLink);
            actions.moveToElement(allUpcomingBikesLink).click().perform();
            logger.info("Clicked on All Upcoming Bikes link");
        } catch (Exception e) {
            logger.error("Failed to click All Upcoming Bikes link: " + e.getMessage());
            throw e;
        }
    }
    
    /**
     * Select Honda brand
     */
    public void selectHondaBrand() {
        try {
            WaitUtils.waitForElementToBeClickable(hondaBrandLink);
            actions.moveToElement(hondaBrandLink).click().perform();
            logger.info("Selected Honda brand");
        } catch (Exception e) {
            logger.error("Failed to select Honda brand: " + e.getMessage());
            throw e;
        }
    }
    
    /**
     * Get list of bike names
     * @return List of bike names
     */
    public List<String> getBikeNames() {
        List<String> bikeNames = new ArrayList<>();
        try {
            logger.info("Fetching bike names...");
            for (WebElement element : bikeNameElements) {
                WaitUtils.waitForElementToBeVisible(element);
                String bikeName = element.getText().trim();
                if (!bikeName.isEmpty()) {
                    bikeNames.add(bikeName);
                    logger.debug("Found bike: " + bikeName);
                }
            }
            logger.info("Total bikes found: " + bikeNames.size());
        } catch (Exception e) {
            logger.error("Failed to get bike names: " + e.getMessage());
        }
        return bikeNames;
    }
    
    /**
     * Get list of bike prices
     * @return List of bike prices
     */
    public List<String> getBikePrices() {
        List<String> prices = new ArrayList<>();
        try {
            logger.info("Fetching bike prices...");
            for (WebElement element : priceElements) {
                WaitUtils.waitForElementToBeVisible(element);
                String price = element.getText().trim();
                if (!price.isEmpty()) {
                    prices.add(price);
                    logger.debug("Found price: " + price);
                }
            }
            logger.info("Total prices found: " + prices.size());
        } catch (Exception e) {
            logger.error("Failed to get bike prices: " + e.getMessage());
        }
        return prices;
    }
    
    /**
     * Get list of expected launch dates
     * @return List of expected dates
     */
    public List<String> getExpectedDates() {
        List<String> dates = new ArrayList<>();
        try {
            logger.info("Fetching expected launch dates...");
            for (WebElement element : dateElements) {
                WaitUtils.waitForElementToBeVisible(element);
                String date = element.getText().trim();
                if (!date.isEmpty()) {
                    dates.add(date);
                    logger.debug("Found date: " + date);
                }
            }
            logger.info("Total dates found: " + dates.size());
        } catch (Exception e) {
            logger.error("Failed to get expected dates: " + e.getMessage());
        }
        return dates;
    }
    
    /**
     * Filter bikes by price under specified maximum
     * @param bikeNames List of bike names
     * @param prices List of prices
     * @param dates List of dates
     * @param maxPrice Maximum price filter
     * @return Filtered data as 2D array [bikes, prices, dates]
     */
    public List<List<String>> filterBikesByPrice(List<String> bikeNames, List<String> prices, 
                                                 List<String> dates, int maxPrice) {
        List<String> filteredBikes = new ArrayList<>();
        List<String> filteredPrices = new ArrayList<>();
        List<String> filteredDates = new ArrayList<>();
        
        try {
            int minSize = Math.min(Math.min(bikeNames.size(), prices.size()), dates.size());
            logger.info("Filtering bikes with price under ₹" + maxPrice);
            
            for (int i = 0; i < minSize; i++) {
                String priceText = prices.get(i);
                // Extract numeric value from price string (e.g., "₹ 2.50 Lakh" -> 250000)
                int priceValue = extractPriceValue(priceText);
                
                if (priceValue > 0 && priceValue <= maxPrice) {
                    filteredBikes.add(bikeNames.get(i));
                    filteredPrices.add(priceText);
                    filteredDates.add(dates.get(i));
                    logger.debug("Included bike: " + bikeNames.get(i) + " - " + priceText);
                }
            }
            
            logger.info("Filtered results - Bikes under ₹" + maxPrice + ": " + filteredBikes.size());
        } catch (Exception e) {
            logger.error("Failed to filter bikes by price: " + e.getMessage());
        }
        
        List<List<String>> result = new ArrayList<>();
        result.add(filteredBikes);
        result.add(filteredPrices);
        result.add(filteredDates);
        return result;
    }
    
    /**
     * Extract numeric price value from price string
     * @param priceText Price text (e.g., "₹ 2.50 Lakh")
     * @return Numeric price value
     */
    private int extractPriceValue(String priceText) {
        try {
            // Remove currency symbols and clean the text
            String cleanPrice = priceText.replaceAll("[₹,\\s]", "").toLowerCase();
            
            if (cleanPrice.contains("lakh")) {
                String numberPart = cleanPrice.replace("lakh", "");
                double lakhValue = Double.parseDouble(numberPart);
                return (int) (lakhValue * 100000); // Convert lakh to numeric value
            } else if (cleanPrice.contains("crore")) {
                String numberPart = cleanPrice.replace("crore", "");
                double croreValue = Double.parseDouble(numberPart);
                return (int) (croreValue * 10000000); // Convert crore to numeric value
            } else {
                // Assume it's already in numeric format
                return Integer.parseInt(cleanPrice);
            }
        } catch (Exception e) {
            logger.warn("Could not parse price: " + priceText);
            return 0;
        }
    }
    
    /**
     * Get all car brands for Chennai
     * @return List of car brand names
     */
    public List<String> getCarBrands() {
        List<String> brands = new ArrayList<>();
        try {
            logger.info("Fetching car brands...");
            for (WebElement element : brandElements) {
                WaitUtils.waitForElementToBeVisible(element);
                String brand = element.getText().trim();
                if (!brand.isEmpty()) {
                    brands.add(brand);
                    logger.debug("Found brand: " + brand);
                }
            }
            logger.info("Total car brands found: " + brands.size());
        } catch (Exception e) {
            logger.error("Failed to get car brands: " + e.getMessage());
        }
        return brands;
    }
} 