# Identify New Bikes - Test Automation Framework

## 📋 Project Overview

This is a comprehensive test automation framework built using Selenium WebDriver, TestNG, and Java to automate testing scenarios for the ZigWheels website. The framework follows industry best practices including Page Object Model, proper logging, configuration management, and detailed reporting.

### 🎯 Test Scenarios Covered

1. **Honda Bikes Identification**: Extract upcoming Honda bikes under ₹4 Lakh with their prices and expected launch dates
2. **Chennai Car Brands**: Fetch all popular car models available in Chennai
3. **Google Login Testing**: Test login functionality with invalid credentials and capture error messages

### 🏗️ Framework Architecture

The framework is built using a **Hybrid Test Automation Framework** approach combining:
- **Page Object Model (POM)** with PageFactory
- **Data-Driven Testing** using Apache POI
- **Configuration Management** using Properties files
- **Keyword-Driven approach** through utility classes
- **Modular Design** for better maintainability

## 📁 Project Structure

```
Identify-New-Bikes-main/
├── src/
│   ├── main/
│   │   ├── java/com/cognizant/bikes/
│   │   │   ├── config/
│   │   │   │   └── ConfigReader.java          # Configuration management
│   │   │   ├── pages/
│   │   │   │   ├── HomePage.java              # Homepage page object
│   │   │   │   ├── UpcomingBikesPage.java     # Bikes listing page object
│   │   │   │   └── LoginPage.java             # Login functionality page object
│   │   │   └── utils/
│   │   │       ├── WaitUtils.java             # Explicit wait utilities
│   │   │       ├── ScreenshotUtils.java       # Screenshot capture utilities
│   │   │       └── ExcelUtils.java            # Apache POI Excel operations
│   │   └── resources/
│   │       └── log4j.properties               # Log4j configuration
│   └── test/
│       ├── java/com/cognizant/bikes/
│       │   ├── base/
│       │   │   ├── BaseTest.java              # Base test class with setup/teardown
│       │   │   └── ExtentReportManager.java   # Enhanced reporting manager
│       │   └── tests/
│       │       └── IdentifyNewBikesTest.java  # Main test class
│       └── resources/
│           ├── config/
│           │   └── config.properties          # Test configuration
│           └── testdata/                      # Excel output directory
├── reports/                                   # ExtentReports output
├── screenshots/                               # Screenshot storage
├── logs/                                      # Log files
├── pom.xml                                    # Maven dependencies
├── testng.xml                                 # TestNG suite configuration
└── README.md                                  # Project documentation
```

## 🛠️ Technologies & Tools Used

| Technology | Version | Purpose |
|------------|---------|---------|
| **Java** | 11+ | Programming language |
| **Selenium WebDriver** | 4.33.0 | Web automation |
| **TestNG** | 7.10.2 | Test framework |
| **Maven** | 3.6+ | Build tool & dependency management |
| **Apache POI** | 5.2.3 | Excel file operations |
| **ExtentReports** | 5.1.2 | Test reporting |
| **Log4j** | 1.2.17 | Logging framework |
| **WebDriverManager** | 6.1.0 | Automatic driver management |

## ⚙️ Setup & Installation

### Prerequisites
- Java 11 or higher
- Maven 3.6 or higher
- Chrome/Firefox/Edge browser
- IDE (IntelliJ IDEA/Eclipse) - Optional

### Installation Steps

1. **Clone the Repository**
   ```bash
   git clone <repository-url>
   cd Identify-New-Bikes-main
   ```

2. **Install Dependencies**
   ```bash
   mvn clean install
   ```

3. **Verify Setup**
   ```bash
   mvn clean compile
   ```

## 🚀 Execution Instructions

### Option 1: Maven Command Line
```bash
# Run all tests
mvn clean test

# Run with specific browser
mvn clean test -Dbrowser=chrome

# Generate reports and open automatically
mvn clean test -Dopen.report=true
```

### Option 2: TestNG XML
```bash
# Run via TestNG suite
mvn test -DsuiteXmlFile=testng.xml
```

### Option 3: IDE Execution
- Right-click on `testng.xml` → Run As → TestNG Suite
- Or run individual test methods from `IdentifyNewBikesTest.java`

## 📊 Configuration Management

### Main Configuration (`src/test/resources/config/config.properties`)
```properties
# Browser Configuration
browser=chrome
headless=false

# Application URLs  
base.url=https://www.zigwheels.com/

# Test Parameters
test.manufacturer=Honda
test.max.price=400000
test.city=Chennai

# Reporting
screenshot.on.failure=true
```

### Logging Configuration (`src/main/resources/log4j.properties`)
- Console and file logging enabled
- Log files stored in `logs/automation.log`
- Different log levels for different packages

## 📈 Test Reports & Outputs

### 1. ExtentReports
- **Location**: `reports/IdentifyNewBikes-Report-{timestamp}.html`
- **Features**: 
  - Detailed test execution steps
  - Screenshots on failure
  - System information
  - Test execution summary
  - Interactive dashboard

### 2. TestNG Reports
- **Location**: `test-output/emailable-report.html`
- **Features**: Standard TestNG HTML reports

### 3. Excel Outputs
- **Honda Bikes**: `src/test/resources/testdata/HondaBikes.xlsx`
- **Chennai Cars**: `src/test/resources/testdata/ChennaiCars.xlsx`

### 4. Screenshots
- **Location**: `screenshots/`
- **Types**: 
  - Failure screenshots (automatic)
  - Manual screenshots for verification
  - Test completion screenshots

### 5. Logs
- **Location**: `logs/automation.log`
- **Content**: Detailed execution logs with timestamps

## 🧪 Test Execution Flow

1. **Setup Phase**
   - Initialize WebDriver based on configuration
   - Setup logging and reporting
   - Navigate to base URL

2. **Test Execution**
   - **Homepage Verification**: Verify ZigWheels homepage loads correctly
   - **Navigation**: Navigate to New Bikes → Upcoming → Honda
   - **Data Extraction**: Extract bike names, prices, and launch dates
   - **Price Filtering**: Filter bikes under ₹4 Lakh
   - **Excel Export**: Export filtered data to Excel
   - **Car Brands**: Navigate to Used Cars → Chennai and extract brands
   - **Login Testing**: Test Google login with invalid credentials
   - **Error Handling**: Capture and validate error messages

3. **Cleanup Phase**
   - Capture final screenshots
   - Generate comprehensive reports
   - Close browser and cleanup resources

## 🔧 Key Features

### ✅ Framework Benefits
- **Modular Design**: Easy to maintain and extend
- **Configuration Driven**: Easy to modify test parameters
- **Cross-Browser Support**: Chrome, Firefox, Edge
- **Detailed Reporting**: Multiple report formats
- **Screenshot Management**: Automatic failure screenshots
- **Proper Logging**: Comprehensive logging with Log4j
- **Data Export**: Excel integration for test data
- **Error Handling**: Robust exception handling
- **Wait Strategies**: Proper explicit waits implementation

### ✅ Best Practices Implemented
- Page Object Model with PageFactory
- Separation of test logic and page logic
- Configuration externalization
- Proper exception handling
- Resource cleanup
- Meaningful assertions
- Detailed logging and reporting

## 🔍 Troubleshooting

### Common Issues & Solutions

1. **WebDriver Issues**
   ```bash
   # Clear Maven dependencies and reinstall
   mvn clean install -U
   ```

2. **Browser Compatibility**
   - Ensure latest Chrome/Firefox is installed
   - WebDriverManager handles driver versions automatically

3. **Permission Issues**
   - Run IDE/Command prompt as Administrator
   - Check folder permissions for reports/screenshots

4. **Configuration Issues**
   - Verify `config.properties` file paths
   - Check log4j configuration

## 📞 Support & Maintenance

### Project Contacts
- **Project**: Identify New Bikes Automation
- **Framework**: Hybrid Test Automation Framework
- **Technology Stack**: Java + Selenium + TestNG + Maven

### Future Enhancements
- CI/CD integration with Jenkins
- Parallel execution support
- API testing integration
- Database validation
- Mobile testing support

---

**Note**: This framework demonstrates enterprise-level test automation practices suitable for large-scale projects. It includes all required components as specified in the project requirements including Selenium, TestNG, Apache POI, Page Object Model, ExtentReports, and comprehensive logging. 