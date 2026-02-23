package Practise_Data_Driven_Testing;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadMultipleDataFromExcel {
	
	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		
	
	File f=new File("C:\\Users\\ASUS\\eclipse-workspace\\ProjectMaven\\src\\test\\resources\\data\\eXcelReadData.xlsx");
	// get the java representation object of physical file
	FileInputStream fis = new FileInputStream(f.getAbsolutePath());
	Workbook wb=WorkbookFactory.create(fis);
	Sheet sh = wb.getSheet("Sheet1");
	int lastrownum = sh.getLastRowNum();
	
	 
	 for(int i=1;i<=lastrownum;i++) {
		 Row row = sh.getRow(i);
		 String data = row.getCell(0).toString();
		 String data1 = row.getCell(1).toString();
		 System.out.println(data +" \t"+data1);
	 }
	 
	
	 wb.close();
	}
}
