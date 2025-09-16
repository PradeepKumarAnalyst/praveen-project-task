package com.adactin.qa.utility;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

public class Utilities {
	 static FileInputStream fis;
   static XSSFWorkbook workbook;
	public static final int IMPLICIT_WAIT_TIME=10;
	public static final int PAGE_LOAD_TIME=5;
	
	
	public static Object[][] getDataFromExcel(String sheetName) {
		
		File excelFile=new File(System.getProperty("user.dir")+"\\src\\main\\java\\com\\adactin\\qa\\testdata\\AdactinTestData.xlsx");
		
			try {
				fis=new FileInputStream(excelFile);
			}		
			 catch (FileNotFoundException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			
				try {
					workbook=new XSSFWorkbook(fis);
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			
			
		XSSFSheet sheet=workbook.getSheet(sheetName);
		int lastRowNumber=sheet.getLastRowNum();
		short lastCellNumber=sheet.getRow(0).getLastCellNum();
		
		Object[][] data=new Object[lastRowNumber][lastCellNumber];
		
		for(int row=0;row<lastRowNumber;row++) {
			
			XSSFRow rowData= sheet.getRow(row+1);
			
			for(int column=0;column<lastCellNumber;column++) {
				
				XSSFCell cellData=rowData.getCell(column);
				CellType cellType=cellData.getCellType();
				
				switch(cellType)
				{
				case STRING:
					data[row][column]=cellData.getStringCellValue();
					break;
				case NUMERIC:
					data[row][column]=cellData.getNumericCellValue();
					break;
				case BOOLEAN:
					data[row][column]=cellData.getBooleanCellValue();
					break;
				
				}
			}
		}
		
		
		return data;
	}
	
	
	
	
	public static String getScreenShot(WebDriver driver,String testName) {
		File srcScreenShot=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		String destinationScreenShotPath=System.getProperty("user.dir")+"\\Screenshot\\"+testName+".png";

		try {
			FileHandler.copy(srcScreenShot, new File(destinationScreenShotPath));
		} catch (IOException e) {
			e.printStackTrace();
		}
		return destinationScreenShotPath;
	}
}
