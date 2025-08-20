package com.cognizant.bikes.base;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.apache.log4j.Logger;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.cognizant.bikes.config.ConfigReader;
import com.cognizant.bikes.utils.ScreenshotUtils;

/**
 * Enhanced ExtentReports manager with better configuration and screenshot integration
 */
public class ExtentReportManager implements ITestListener {
    
    private static final Logger logger = Logger.getLogger(ExtentReportManager.class);
    private ExtentSparkReporter sparkReporter;
    private ExtentReports extent;
    private ExtentTest test;
    private String reportName;
    
    @Override
    public void onStart(ITestContext testContext) {
        logger.info("Starting ExtentReports configuration...");
        
        // Create timestamp for unique report naming
        String timeStamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
        reportName = "IdentifyNewBikes-Report-" + timeStamp + ".html";
        
        // Create reports directory if it doesn't exist
        String reportPath = ConfigReader.getProperty("report.path");
        if (reportPath == null) reportPath = "reports/";
        
        File reportDir = new File(reportPath);
        if (!reportDir.exists()) {
            reportDir.mkdirs();
            logger.info("Created reports directory: " + reportDir.getAbsolutePath());
        }
        
        // Configure Spark Reporter
        sparkReporter = new ExtentSparkReporter(reportPath + reportName);
        configureSparkReporter();
        
        // Configure ExtentReports
        extent = new ExtentReports();
        extent.attachReporter(sparkReporter);
        configureExtentReports(testContext);
        
        logger.info("ExtentReports initialized successfully: " + reportPath + reportName);
    }
    
    /**
     * Configure Spark Reporter settings
     */
    private void configureSparkReporter() {
        sparkReporter.config().setDocumentTitle(ConfigReader.getProperty("report.title"));
        sparkReporter.config().setReportName(ConfigReader.getProperty("report.name"));
        sparkReporter.config().setTheme(Theme.STANDARD);
        
        // Add custom CSS for better appearance
        sparkReporter.config().setCss(
            ".r-img { width: 30%; } " +
            ".test-title { font-size: 16px; font-weight: bold; } " +
            ".category-name { background-color: #28a745; color: white; }"
        );
        
        // Add custom JavaScript
        sparkReporter.config().setJs(
            "document.getElementsByClassName('logo')[0].style.display='none';"
        );
    }
    
    /**
     * Configure ExtentReports system information
     */
    private void configureExtentReports(ITestContext testContext) {
        extent.setSystemInfo("Application", "ZigWheels Bike Identification");
        extent.setSystemInfo("Test Suite", "Identify New Bikes Automation");
        extent.setSystemInfo("Environment", "QA");
        extent.setSystemInfo("User Name", System.getProperty("user.name"));
        extent.setSystemInfo("Operating System", System.getProperty("os.name"));
        extent.setSystemInfo("Java Version", System.getProperty("java.version"));
        extent.setSystemInfo("Browser", ConfigReader.getBrowser());
        extent.setSystemInfo("Base URL", ConfigReader.getBaseUrl());
        extent.setSystemInfo("Max Price Filter", "₹" + ConfigReader.getMaxPrice());
        extent.setSystemInfo("Test City", ConfigReader.getCity());
        extent.setSystemInfo("Manufacturer", ConfigReader.getManufacturer());
        
        // Add TestNG suite information if available
        if (testContext != null) {
            extent.setSystemInfo("Suite Name", testContext.getSuite().getName());
            extent.setSystemInfo("Test Name", testContext.getCurrentXmlTest().getName());
        }
        
        logger.info("ExtentReports system information configured");
    }
    
    @Override
    public void onTestStart(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        String testDescription = result.getMethod().getDescription();
        
        test = extent.createTest(testName);
        
        if (testDescription != null && !testDescription.isEmpty()) {
            test.info("Test Description: " + testDescription);
        }
        
        // Add test categories
        String[] groups = result.getMethod().getGroups();
        if (groups.length > 0) {
            test.assignCategory(groups);
        } else {
            // Default category based on test class
            test.assignCategory(result.getTestClass().getRealClass().getSimpleName());
        }
        
        test.info("Test started: " + testName);
        logger.info("ExtentReports test started: " + testName);
    }
    
    @Override
    public void onTestSuccess(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        
        test.log(Status.PASS, "✅ Test passed: " + testName);
        test.info("Execution time: " + (result.getEndMillis() - result.getStartMillis()) + " ms");
        
        // Add screenshot for passed tests if configured
        try {
            String screenshotPath = ScreenshotUtils.captureScreenshot(BaseTest.getDriver(), "PASSED_" + testName);
            if (screenshotPath != null) {
                test.addScreenCaptureFromPath(screenshotPath, "Test Passed Screenshot");
            }
        } catch (Exception e) {
            logger.warn("Could not capture success screenshot: " + e.getMessage());
        }
        
        logger.info("ExtentReports test passed: " + testName);
    }
    
    @Override
    public void onTestFailure(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        Throwable throwable = result.getThrowable();
        
        test.log(Status.FAIL, "❌ Test failed: " + testName);
        
        if (throwable != null) {
            test.log(Status.FAIL, "Error details: " + throwable.getMessage());
            test.log(Status.FAIL, "Stack trace: " + getStackTrace(throwable));
        }
        
        test.info("Execution time: " + (result.getEndMillis() - result.getStartMillis()) + " ms");
        
        // Capture and attach screenshot for failed tests
        try {
            String screenshotPath = ScreenshotUtils.captureFailureScreenshot(BaseTest.getDriver(), testName);
            if (screenshotPath != null) {
                test.addScreenCaptureFromPath(screenshotPath, "Failure Screenshot");
                test.fail("Screenshot captured at: " + screenshotPath);
            }
        } catch (Exception e) {
            logger.error("Could not capture failure screenshot: " + e.getMessage());
            test.warning("Screenshot capture failed: " + e.getMessage());
        }
        
        logger.error("ExtentReports test failed: " + testName);
    }
    
    @Override
    public void onTestSkipped(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        Throwable throwable = result.getThrowable();
        
        test.log(Status.SKIP, "⏭️ Test skipped: " + testName);
        
        if (throwable != null) {
            test.log(Status.SKIP, "Skip reason: " + throwable.getMessage());
        }
        
        logger.warn("ExtentReports test skipped: " + testName);
    }
    
    @Override
    public void onFinish(ITestContext testContext) {
        if (extent != null) {
            extent.flush();
            logger.info("ExtentReports flushed successfully");
        }
        
        // Add test execution summary
        addTestExecutionSummary(testContext);
        
        String reportPath = ConfigReader.getProperty("report.path") + reportName;
        String absoluteReportPath = new File(reportPath).getAbsolutePath();
        logger.info("ExtentReports generated: " + absoluteReportPath);
        
        // Auto-open report in default browser (if configured)
        if (ConfigReader.isReportAutoOpen()) {
            try {
                File reportFile = new File(reportPath);
                if (reportFile.exists()) {
                    // For Windows systems, use Desktop.browse() or cmd start
                    if (System.getProperty("os.name").toLowerCase().contains("windows")) {
                        try {
                            // Try using Desktop API first (more reliable)
                            if (java.awt.Desktop.isDesktopSupported()) {
                                java.awt.Desktop.getDesktop().browse(reportFile.toURI());
                                logger.info("✅ ExtentReport opened automatically in default browser");
                                System.out.println("\n🎯 REPORT OPENED: " + absoluteReportPath);
                                System.out.println("📊 ExtentReport is now open in your default browser!");
                            } else {
                                // Fallback to Windows command
                                ProcessBuilder pb = new ProcessBuilder("cmd", "/c", "start", reportFile.getAbsolutePath());
                                pb.start();
                                logger.info("✅ ExtentReport opened using Windows cmd command");
                                System.out.println("\n🎯 REPORT OPENED: " + absoluteReportPath);
                            }
                        } catch (Exception e) {
                            logger.warn("Desktop.browse failed, trying cmd fallback: " + e.getMessage());
                            // Final fallback for Windows
                            Runtime.getRuntime().exec("rundll32 url.dll,FileProtocolHandler " + absoluteReportPath);
                            logger.info("✅ ExtentReport opened using rundll32 command");
                        }
                    } else {
                        // For other operating systems (Linux, Mac)
                        java.awt.Desktop.getDesktop().browse(reportFile.toURI());
                        logger.info("✅ ExtentReport opened automatically in default browser");
                    }
                } else {
                    logger.error("❌ Report file not found: " + absoluteReportPath);
                }
            } catch (Exception e) {
                logger.error("❌ Could not auto-open report: " + e.getMessage());
                System.out.println("\n⚠️  Report generated but auto-open failed.");
                System.out.println("📁 Please manually open: " + absoluteReportPath);
            }
        } else {
            logger.info("📋 Auto-open disabled in configuration");
            System.out.println("\n📋 Report generated (auto-open disabled)");
        }
        
        // Display report location in console
        System.out.println("\n" + "=".repeat(80));
        System.out.println("📋 EXTENT REPORT GENERATED");
        System.out.println("=".repeat(80));
        System.out.println("📁 File Location: " + absoluteReportPath);
        System.out.println("🌐 Report Name: " + reportName);
        System.out.println("⏰ Generated: " + new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()));
        System.out.println("=".repeat(80));
    }
    
    /**
     * Add test execution summary to the report
     */
    private void addTestExecutionSummary(ITestContext testContext) {
        try {
            ExtentTest summaryTest = extent.createTest("📊 Test Execution Summary");
            
            int totalTests = testContext.getAllTestMethods().length;
            int passedTests = testContext.getPassedTests().size();
            int failedTests = testContext.getFailedTests().size();
            int skippedTests = testContext.getSkippedTests().size();
            
            summaryTest.info("Total Tests: " + totalTests);
            summaryTest.info("Passed: " + passedTests);
            summaryTest.info("Failed: " + failedTests);
            summaryTest.info("Skipped: " + skippedTests);
            summaryTest.info("Success Rate: " + String.format("%.2f%%", 
                (passedTests * 100.0) / (totalTests > 0 ? totalTests : 1)));
            
            long startTime = testContext.getStartDate().getTime();
            long endTime = testContext.getEndDate().getTime();
            summaryTest.info("Total Execution Time: " + (endTime - startTime) + " ms");
            
            summaryTest.pass("Test execution summary completed");
            
        } catch (Exception e) {
            logger.error("Failed to add test execution summary: " + e.getMessage());
        }
    }
    
    /**
     * Get formatted stack trace
     */
    private String getStackTrace(Throwable throwable) {
        StringBuilder sb = new StringBuilder();
        for (StackTraceElement element : throwable.getStackTrace()) {
            sb.append(element.toString()).append("\n");
        }
        return sb.toString();
    }
} 