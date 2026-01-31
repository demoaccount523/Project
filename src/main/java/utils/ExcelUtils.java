package utils;

import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFCell;
import java.io.File;
import java.io.FileOutputStream;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ExcelUtils 
{
    public static void writeToExcel(String flightName, String duration, String source, String destination) 
    {
        String excel_Path = ConfigReader.getProperty("excelPath");
        String timestamp = new SimpleDateFormat("yyyy_MM_dd_HHmmss").format(new Date()); //gives the current Date and Time
        String currentReportPath = excel_Path.replace(".xlsx", "") + "_" + timestamp + ".xlsx";
        File file = new File(currentReportPath);
        
        // Using XSSF specific classes throughout
        XSSFWorkbook workbook;
        XSSFSheet sheet;

        try 
        {      
                workbook = new XSSFWorkbook();
                sheet = workbook.createSheet("Ixigo Results");
                
                
                String[] headers = {"Serial No", "Flight Name", "From", "Duration", "To"};
                XSSFRow headerRow = sheet.createRow(0);
                for (int i = 0; i < 5; i++) {
                    headerRow.createCell(i).setCellValue(headers[i]);
                }
            

            // 2. Find the last row used so we can append to the next one
            int lastRowNum = sheet.getLastRowNum();
            XSSFRow row = sheet.createRow(lastRowNum + 1);

            // 3. Write the data
            row.createCell(0).setCellValue(lastRowNum + 1);
            row.createCell(1).setCellValue(flightName);
            row.createCell(2).setCellValue(source);
            row.createCell(3).setCellValue(duration);
            row.createCell(4).setCellValue(destination);
            

			for (int i = 0; i < headers.length; i++) 
			{
			            sheet.autoSizeColumn(i);
			}


            // 4. Save the file back to the same path
            try (FileOutputStream fileOut = new FileOutputStream(file)) 
            {
                workbook.write(fileOut);
                workbook.close();
                System.out.println("Row added to Excel for: " + source);
            }
        } catch (Exception e)
        {
            e.printStackTrace();
        }
        
    }
    
}