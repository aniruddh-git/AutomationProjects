package com.hm.DataProvider;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import com.hm.Utils.FileConstraints;



public class Dataprovider {
	
	private Dataprovider()
	{  }
	
	public static Object[][] getData()
	{
		
		Object[][] testData=null;
		try {
     
			FileInputStream fileInputStream=new FileInputStream(FileConstraints.FILE_DATA_PROVIDER);
		
		XSSFWorkbook workbook = new XSSFWorkbook(fileInputStream);
		
		Sheet sheet = workbook.getSheetAt(0);
		
		int lastRowIndex=sheet.getLastRowNum();
		
		testData = new Object[lastRowIndex][1];
		
		for(int currentRowIndex = 1; currentRowIndex<=lastRowIndex; currentRowIndex++)
		{
			Row row = sheet.getRow(currentRowIndex);
			
			testData[currentRowIndex-1][0]=row.getCell(0).getStringCellValue(); 
	
				
		}
		fileInputStream.close();
		}
		
		catch(IOException exe)
		{
			exe.printStackTrace();
		}
		return testData;
		
	}
	
	
	
	public static Object[][] PostDistance()
	{
		
		Object[][] testData=null;
		try {
        
			FileInputStream fileInputStream=new FileInputStream(FileConstraints.FILE_DATA_PROVIDER);
		
		XSSFWorkbook workbook = new XSSFWorkbook(fileInputStream);
		
		Sheet sheet = workbook.getSheetAt(1);
		
		int lastRowIndex=sheet.getLastRowNum();
		
		testData = new Object[lastRowIndex][2];
		
		for(int currentRowIndex = 1; currentRowIndex<=lastRowIndex; currentRowIndex++)
		{
			Row row = sheet.getRow(currentRowIndex);
			
			testData[currentRowIndex-1][0]=row.getCell(0).getStringCellValue(); 
		testData[currentRowIndex-1][1]=row.getCell(1).getStringCellValue();		
				
		}
		fileInputStream.close();
		}
		
		catch(IOException exe)
		{
			exe.printStackTrace();
		}
		return testData;
		
	}
	
	public static Object[][] PostFavorites()
	{
		
		Object[][] testData=null;
		try {       
			FileInputStream fileInputStream=new FileInputStream(FileConstraints.FILE_DATA_PROVIDER);
		
		XSSFWorkbook workbook = new XSSFWorkbook(fileInputStream);
		
		Sheet sheet = workbook.getSheetAt(2);
		
		int lastRowIndex=sheet.getLastRowNum();
		
		testData = new Object[lastRowIndex][2];
		
		for(int currentRowIndex = 1; currentRowIndex<=lastRowIndex; currentRowIndex++)
		{
			Row row = sheet.getRow(currentRowIndex);
			
			testData[currentRowIndex-1][0]=row.getCell(0).getStringCellValue(); 
		testData[currentRowIndex-1][1]=row.getCell(1).getStringCellValue();		
				
		}
		fileInputStream.close();
		}
		
		catch(IOException exe)
		{
			exe.printStackTrace();
		}
		return testData;
		
	}
	
	
	
	public static Object[][] PatchNoteOfAirport()
	{
		
		Object[][] testData=null;
		try {        
			FileInputStream fileInputStream=new FileInputStream(FileConstraints.FILE_DATA_PROVIDER);
		
		XSSFWorkbook workbook = new XSSFWorkbook(fileInputStream);
		
		Sheet sheet = workbook.getSheetAt(3);
		
		int lastRowIndex=sheet.getLastRowNum();
		
testData = new Object[lastRowIndex][1];
		
		for(int currentRowIndex = 1; currentRowIndex<=lastRowIndex; currentRowIndex++)
		{
			Row row = sheet.getRow(currentRowIndex);
			
			testData[currentRowIndex-1][0]=row.getCell(0).getStringCellValue();
			
			System.out.println(testData[currentRowIndex-1][0]);
	
				
		}
		fileInputStream.close();
		}
		
		catch(IOException exe)
		{
			exe.printStackTrace();
		}
		return testData;
		
	}
	
	
	
}