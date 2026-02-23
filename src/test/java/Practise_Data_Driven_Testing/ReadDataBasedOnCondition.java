package Practise_Data_Driven_Testing;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadDataBasedOnCondition {
 
	 
	  public static void main(String[] args) throws EncryptedDocumentException, IOException {
			String data1="";
			String data2="";
			String data3="";
			Boolean flag=false;
			String expectedtestid="tc_100";
			File f=new File("C:\\Users\\ASUS\\eclipse-workspace\\ProjectMaven\\src\\test\\resources\\data\\WorkingwithExcelfile.xlsx");
			// get the java representation object of physical file
			FileInputStream fis = new FileInputStream(f.getAbsolutePath());
			Workbook wb=WorkbookFactory.create(fis);
			Sheet sh = wb.getSheet("Sheet1");
			int rowcount = sh.getLastRowNum();
			for(int i=0;i<=rowcount;i++) {
				String data="";
				try {
				 data = sh.getRow(i).getCell(0).toString();
				 if(data.equals(expectedtestid)) {
					 flag=true;
					 data1 = sh.getRow(i).getCell(1).toString();
					 data2 = sh.getRow(i).getCell(2).toString();
					 data3 = sh.getRow(i).getCell(3).toString();
				 }
				}catch (Exception e) {}
				}
			if(flag==true) {
			System.out.println(data1);
			System.out.println(data2);
			System.out.println(data3);
			}else {
				System.out.println(expectedtestid+ " id is not availble");
			}
			wb.close();
			}
}

