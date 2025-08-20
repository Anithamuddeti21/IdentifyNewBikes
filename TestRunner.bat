@echo off
echo ====================================================================
echo  IDENTIFY NEW BIKES - TEST AUTOMATION WITH AUTO-OPEN REPORT
echo ====================================================================
echo.

echo 🚀 Starting test execution...
echo 📋 Tests will run and ExtentReport will open automatically
echo.

:: Run tests using TestNG (if available) or fallback method
echo ⚡ Executing Honda Bikes Test Suite...
echo.

:: Check if we can run with Java directly
if exist "target\classes" (
    echo 📁 Using compiled classes...
    java -cp "target\classes;target\test-classes" org.testng.TestNG testng.xml
) else (
    echo ⚠️  Compiled classes not found. Please compile the project first.
    echo 💡 Run: mvn clean compile test-compile
    pause
    exit /b 1
)

echo.
echo ✅ Test execution completed!
echo 📊 ExtentReport should have opened automatically in your browser
echo 📁 If not opened, check the reports/ directory
echo.

:: List recent reports
echo 📋 Recent reports generated:
dir reports\*.html /o-d 2>nul | findstr /i "\.html"

echo.
echo 🎯 Press any key to exit...
pause >nul 