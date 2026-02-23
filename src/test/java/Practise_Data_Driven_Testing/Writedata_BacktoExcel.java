package Practise_Data_Driven_Testing;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class Writedata_BacktoExcel {
public static void main(String[] args) throws EncryptedDocumentException, IOException {
	File f=new File("C:\\Users\\ASUS\\eclipse-workspace\\ProjectMaven\\Data\\WorkingwithExcelfile.xlsx");
	// get the java representation object of physical file
	FileInputStream fis = new FileInputStream(f.getAbsolutePath());
	Workbook wb=WorkbookFactory.create(fis);
	Sheet sh = wb.getSheet("Sheet1");
	sh.getRow(1).createCell(4).setCellValue("PASS");
	FileOutputStream fos=new FileOutputStream(f.getAbsolutePath());
	wb.write(fos);
	wb.close();
}
}
