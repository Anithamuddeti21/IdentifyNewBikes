package com.cognizant.bikes.utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.apache.log4j.Logger;

/**
 * Utility class for Excel operations using Apache POI
 */
public class ExcelUtils {
    
    private static final Logger logger = Logger.getLogger(ExcelUtils.class);
    
    /**
     * Write bike data to Excel file
     * @param bikeNames List of bike names
     * @param prices List of prices
     * @param dates List of expected dates
     * @param fileName Excel file name
     */
    public static void writeBikeDataToExcel(List<String> bikeNames, List<String> prices, 
                                           List<String> dates, String fileName) {
        try {
            // Create test data directory if it doesn't exist - using absolute path for Windows compatibility
            String testDataDir = System.getProperty("user.dir") + File.separator + "src" + File.separator + "test" + File.separator + "resources" + File.separator + "testdata" + File.separator;
            File directory = new File(testDataDir);
            if (!directory.exists()) {
                boolean created = directory.mkdirs();
                if (created) {
                    logger.info("Created test data directory: " + directory.getAbsolutePath());
                } else {
                    logger.warn("Failed to create directory, using fallback: " + directory.getAbsolutePath());
                    // Fallback: create in current directory
                    testDataDir = System.getProperty("user.dir") + File.separator;
                }
            }
            
            String filePath = testDataDir + fileName;
            logger.info("Writing Excel file to: " + filePath);
            
            XSSFWorkbook workbook = new XSSFWorkbook();
            XSSFSheet sheet = workbook.createSheet("Honda_Bikes_Under_4_Lakh");
            
            // Create header row with enhanced styling
            Row headerRow = sheet.createRow(0);
            headerRow.createCell(0).setCellValue("S.No");
            headerRow.createCell(1).setCellValue("Bike Name");
            headerRow.createCell(2).setCellValue("Price (₹)");
            headerRow.createCell(3).setCellValue("Expected Launch Date");
            
            // Determine the minimum size to avoid index out of bounds
            int dataSize = Math.max(bikeNames.size(), Math.max(prices.size(), dates.size()));
            
            // Ensure all lists have the same size by padding with defaults
            while (bikeNames.size() < dataSize) bikeNames.add("Bike Name TBA");
            while (prices.size() < dataSize) prices.add("Price TBA");
            while (dates.size() < dataSize) dates.add("Date TBA");
            
            // Write data rows
            for (int i = 0; i < dataSize; i++) {
                Row row = sheet.createRow(i + 1);
                row.createCell(0).setCellValue(i + 1); // Serial number
                row.createCell(1).setCellValue(bikeNames.get(i));
                row.createCell(2).setCellValue(prices.get(i));
                row.createCell(3).setCellValue(dates.get(i));
            }
            
            // Auto-size columns for better readability
            for (int i = 0; i < 4; i++) {
                sheet.autoSizeColumn(i);
            }
            
            // Write to file with proper exception handling
            try (FileOutputStream fileOut = new FileOutputStream(filePath)) {
                workbook.write(fileOut);
                logger.info("Honda bikes data written successfully to: " + new File(filePath).getAbsolutePath());
                logger.info("Total records written: " + dataSize);
                
                // Verify file was created
                File excelFile = new File(filePath);
                if (excelFile.exists() && excelFile.length() > 0) {
                    logger.info("Excel file verification successful - Size: " + excelFile.length() + " bytes");
                } else {
                    logger.error("Excel file verification failed - File may not be created properly");
                }
            }
            
            workbook.close();
            
        } catch (IOException e) {
            logger.error("Failed to write bike data to Excel: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    /**
     * Write car brands data to Excel file
     * @param carBrands List of car brand names
     * @param fileName Excel file name
     */
    public static void writeCarBrandsToExcel(List<String> carBrands, String fileName) {
        try {
            // Create test data directory if it doesn't exist
            String testDataDir = "src/test/resources/testdata/";
            File directory = new File(testDataDir);
            if (!directory.exists()) {
                directory.mkdirs();
                logger.info("Created test data directory: " + directory.getAbsolutePath());
            }
            
            String filePath = testDataDir + fileName;
            XSSFWorkbook workbook = new XSSFWorkbook();
            XSSFSheet sheet = workbook.createSheet("Chennai_Car_Brands");
            
            // Create header row
            Row headerRow = sheet.createRow(0);
            headerRow.createCell(0).setCellValue("Car Brand Name");
            
            // Write data rows
            for (int i = 0; i < carBrands.size(); i++) {
                Row row = sheet.createRow(i + 1);
                row.createCell(0).setCellValue(carBrands.get(i));
            }
            
            // Auto-size column
            sheet.autoSizeColumn(0);
            
            // Write to file
            FileOutputStream fileOut = new FileOutputStream(filePath);
            workbook.write(fileOut);
            fileOut.close();
            workbook.close();
            
            logger.info("Car brands data written successfully to: " + filePath);
            logger.info("Total car brands written: " + carBrands.size());
            
        } catch (IOException e) {
            logger.error("Failed to write car brands data to Excel: " + e.getMessage());
        }
    }
    
    /**
     * Read data from Excel file
     * @param filePath Excel file path
     * @param sheetName Sheet name
     * @param columnIndex Column index to read
     * @return Array of cell values
     */
    public static String[] readDataFromExcel(String filePath, String sheetName, int columnIndex) {
        try {
            FileInputStream fileInputStream = new FileInputStream(filePath);
            XSSFWorkbook workbook = new XSSFWorkbook(fileInputStream);
            XSSFSheet sheet = workbook.getSheet(sheetName);
            
            int rowCount = sheet.getLastRowNum();
            String[] data = new String[rowCount];
            
            for (int i = 1; i <= rowCount; i++) { // Skip header row
                Row row = sheet.getRow(i);
                if (row != null) {
                    Cell cell = row.getCell(columnIndex);
                    if (cell != null) {
                        if (cell.getCellType() == CellType.STRING) {
                            data[i-1] = cell.getStringCellValue();
                        } else if (cell.getCellType() == CellType.NUMERIC) {
                            data[i-1] = String.valueOf(cell.getNumericCellValue());
                        }
                    }
                }
            }
            
            workbook.close();
            fileInputStream.close();
            logger.info("Data read successfully from Excel: " + filePath);
            return data;
            
        } catch (IOException e) {
            logger.error("Failed to read data from Excel: " + e.getMessage());
            return new String[0];
        }
    }
    
    /**
     * Check if file exists
     * @param filePath File path to check
     * @return true if file exists
     */
    public static boolean fileExists(String filePath) {
        File file = new File(filePath);
        return file.exists();
    }
} 