# Project Setup Instructions

## Prerequisites Installation Checklist

### ✅ Step 1: Java Development Kit (JDK)
- [ ] Download and install JDK 11 or higher
- [ ] Verify installation: `java -version` in command prompt
- [ ] Set JAVA_HOME environment variable

### ✅ Step 2: IDE Setup

#### For IntelliJ IDEA:
- [ ] Install TestNG Plugin
- [ ] Enable Maven Plugin  
- [ ] Import project as Maven project

#### For Eclipse:
- [ ] Install TestNG Plugin from Eclipse Marketplace
- [ ] Import project as "Existing Maven Project"

#### For VS Code:
- [ ] Install "Extension Pack for Java"
- [ ] Install "TestNG Runner for Java"

### ✅ Step 3: Browser Setup
- [ ] Install latest Chrome browser
- [ ] Ensure Chrome is in default location
- [ ] WebDriverManager will auto-download ChromeDriver

### ✅ Step 4: Project Dependencies
All dependencies are managed by Maven in pom.xml:
- Selenium WebDriver 4.33.0
- TestNG 7.10.2  
- Apache POI 5.2.3
- ExtentReports 5.1.2
- WebDriverManager 6.1.0
- Log4j 1.2.17

## Quick Verification Commands

```bash
# Check Java installation
java -version

# Check if Chrome is installed (Windows)
"C:\Program Files\Google\Chrome\Application\chrome.exe" --version

# Or check Chrome version in browser: chrome://version/
```

## Project Structure Verification

After setup, your project should have:
```
src/
├── main/java/com/cognizant/bikes/
│   ├── config/ConfigReader.java
│   ├── pages/HomePage.java
│   └── utils/WaitUtils.java
└── test/java/com/cognizant/bikes/
    ├── base/BaseTest.java
    ├── tests/WorkingTest.java
    └── tests/SimpleTest.java
```

## Running Tests

1. **Simple Test**: Right-click `working-testng.xml` → Run As → TestNG Suite
2. **Original Test**: Right-click `original-testng.xml` → Run As → TestNG Suite  
3. **Individual Test**: Right-click `WorkingTest.java` → Run As → TestNG Test

## Troubleshooting

### Issue: "mvn command not found"
**Solution**: Use IDE's built-in Maven or install Maven manually

### Issue: "ChromeDriver not found" 
**Solution**: WebDriverManager handles this automatically - ensure Chrome browser is installed

### Issue: "TestNG not found"
**Solution**: Install TestNG plugin for your IDE

### Issue: "Cannot resolve imports"
**Solution**: Right-click project → Maven → Reload Projects 