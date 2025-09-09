package com.TheITDepot.dataprovider;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelDataProvider {
	
	private ExcelDataProvider() {}
	
	public static Object[][] getSignUpDetails() throws IOException{
		
		Object[][] data=null;
		
		try
		{
		File file = new File(System.getProperty("user.dir")+"\\src\\main\\resources\\ExcelSheetData.xlsx");
		FileInputStream fis = new FileInputStream(file);
		XSSFWorkbook workbook = new XSSFWorkbook(fis);
		XSSFSheet sheet = workbook.getSheetAt(0);
		int noOfRows=sheet.getPhysicalNumberOfRows();
		int noOfColumns=sheet.getRow(0).getLastCellNum();
//		System.out.println(noOfRows);
//		System.out.println(noOfColumns);
		
		data=new Object[noOfRows-1][noOfColumns];
		
		for(int i=1;i<noOfRows;i++)
		{
			for(int j=0;j<noOfColumns;j++)
			{
				DataFormatter df=new DataFormatter();
				data[i-1][j]=df.formatCellValue(sheet.getRow(i).getCell(j));
//				System.out.print(data[i-1][j]+" ");
				
			}System.out.println();
		}
 
		//workbook.close();
		fis.close();
		}
		catch(Exception exe)
		{
			exe.printStackTrace();
		}
		return data;
	}
	
	
    public static List<String> readAddressData() throws IOException {
        List<String> data = new ArrayList<>();
        File filePath = new File(System.getProperty("user.dir")+"\\src\\main\\resources\\ExcelSheetData.xlsx");
        FileInputStream inputStream = new FileInputStream(filePath);
        XSSFWorkbook workbook = new XSSFWorkbook(inputStream);
        XSSFSheet sheet = workbook.getSheet("Address");
        int rowCount = sheet.getPhysicalNumberOfRows();
        XSSFRow row = sheet.getRow(1); // Assuming the data is in the second row
        if (row != null) {
            int cellCount = row.getPhysicalNumberOfCells();
            for (int j = 0; j < cellCount; j++) {
                XSSFCell cell = row.getCell(j);
                if (cell.getCellType() == CellType.STRING) {
                    data.add(cell.getStringCellValue());
                }
                else if (cell.getCellType() == CellType.NUMERIC) {
                    data.add(String.valueOf(cell.getNumericCellValue()));
                }
            }
        }
        return data.subList(0, 8); // Return only the first 6 elements
    }
    
    
//    public static List<String> readLoginData() throws IOException {
//        List<String> data = new ArrayList<>();
//        File filePath = new File(System.getProperty("user.dir")+"\\src\\main\\resources\\ExcelSheetData.xlsx");
//        FileInputStream inputStream = new FileInputStream(filePath);
//        XSSFWorkbook workbook = new XSSFWorkbook(inputStream);
//        XSSFSheet sheet = workbook.getSheet("SignUpData");
//        int rowCount = sheet.getPhysicalNumberOfRows();
//        XSSFRow row = sheet.getRow(1); // Assuming the data is in the second row
//        if (row != null) {
//            int cellCount = row.getPhysicalNumberOfCells();
//            for (int j = 0; j < cellCount; j++) {
//                XSSFCell cell = row.getCell(j);
//                if (cell.getCellType() == CellType.STRING) {
//                    data.add(cell.getStringCellValue());
//                }
//                else if (cell.getCellType() == CellType.NUMERIC) {
//                    data.add(String.valueOf(cell.getNumericCellValue()));
//                }
//            }
//        }
//        return data.subList(2, 4); // Return only the first 6 elements
//    }

}
