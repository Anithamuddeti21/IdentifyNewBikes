@echo off
echo Starting Honda Bikes Excel Extraction Test...
echo.

:: Set Java classpath with all required JAR files
set CLASSPATH=target\classes;target\test-classes

:: Add all JAR files from target\lib (if they exist)
for %%i in (target\lib\*.jar) do set CLASSPATH=!CLASSPATH!;%%i

:: Try to run using compiled classes
echo Running Honda Bikes Test...
java -cp "%CLASSPATH%" org.testng.TestNG testng.xml

if %ERRORLEVEL% NEQ 0 (
    echo.
    echo TestNG execution failed. Trying alternative approach...
    echo.
    
    :: Try running the test class directly if TestNG fails
    java -cp "%CLASSPATH%" com.cognizant.bikes.tests.IdentifyNewBikesCompleteTest
)

echo.
echo Test execution completed!
echo Check the following for results:
echo - Excel files: src\test\resources\testdata\
echo - Reports: reports\
echo - Screenshots: screenshots\
echo - Logs: logs\automation.log
echo.
pause 