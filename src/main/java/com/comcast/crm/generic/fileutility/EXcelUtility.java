package com.comcast.crm.generic.fileutility;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class EXcelUtility {

	public String getdataFromExcel(String sheetName,int rowNum,int celNum) throws EncryptedDocumentException, IOException {
		FileInputStream fis=new FileInputStream("./Data/WorkingwithExcelfile.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		String data = wb.getSheet(sheetName).getRow(rowNum).getCell(celNum).getStringCellValue();
		return data;
	}
	
	public int getRowCount(String SheetName) throws EncryptedDocumentException, IOException {
		FileInputStream fis=new FileInputStream("./testdata/WorkingwithExcelfile.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		int rowNum = wb.getSheet(SheetName).getLastRowNum();
				return rowNum;
	}
	
	public void setDataIntoExcel(String sheetName,int rowNum,int celNum,String Data) throws EncryptedDocumentException, IOException {
		FileInputStream fis=new FileInputStream("./testdata/WorkingwithExcelfile.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		 wb.getSheet(sheetName).getRow(rowNum).createCell(celNum);
		 FileOutputStream fos=new FileOutputStream("./testdata/WorkingwithExcelfile.xlsx");
		 wb.write(fos);
		  wb.close();
	}
}
