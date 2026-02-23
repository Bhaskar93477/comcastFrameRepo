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

public class ReadDataFromExcelTest {
public static void main(String[] args) throws EncryptedDocumentException, IOException {
	File f=new File("C:\\Users\\ASUS\\eclipse-workspace\\ProjectMaven\\src\\test\\resources\\data\\WorkingwithExcelfile.xlsx");
	// get the java representation object of physical file
	FileInputStream fis = new FileInputStream(f.getAbsolutePath());
	Workbook wb=WorkbookFactory.create(fis);
	Sheet sh = wb.getSheet("Sheet1");
	Row row = sh.getRow(1);
//    double data = row.getCell(3).getNumericCellValue();
//	String data = row.getCell(3).getStringCellValue();
	String data = row.getCell(3).toString();
	System.out.println(data);
	wb.close();
}
}
