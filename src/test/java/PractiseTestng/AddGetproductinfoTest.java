package PractiseTestng;

import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.comcast.crm.generic.fileutility.EXcelUtility;

public class AddGetproductinfoTest {

	@Test(dataProvider = "getData")
	public void getProductInfoTest(String brandName,String productName) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.amazon.in/");
		
		//search product
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys(brandName,Keys.ENTER);
		
		//capture product info
		String x="//span[text()='"+productName+"']/../../../../div[@class='puisg-row puis-desktop-list-row']/div/div/div/div/div/a/span/span[@aria-hidden='true']/span[@class='a-price-whole']";
		String price=driver.findElement(By.xpath(x)).getText();
		System.out.println(price);
		driver.close();
	}
	
	 @DataProvider
	  public Object[][] getData() throws EncryptedDocumentException, IOException{
//		 
//		 EXcelUtility eLib=new EXcelUtility();
//		 int rowCoount = eLib.getRowCount("Sheet1");
		 
		  Object[][] objArr = new Object[3][2];
		  
//		  for(int i=0;i<rowCoount;i++) {
//			  objArr[i][0]=eLib.getdataFromExcel("Sheet1", i+1, 0);
//			  objArr[i][1]=eLib.getdataFromExcel("Sheet1", i+1, 1);
//		  }
		  objArr[0][0]="iphone";
		  objArr[0][1]="iPhone 16 Plus 128 GB: 5G Mobile Phone with Camera Control, A18 Chip and a Big Boost in Battery Life. Works with AirPods; Black";
	
		  
		  objArr[1][0]="iphone";
		  objArr[1][1]="iPhone 17 Pro 256 GB: 15.93 cm (6.3″) Display with Promotion up to 120Hz, A19 Pro Chip, Breakthrough Battery Life, Pro Fusion Camera System with Center Stage Front Camera; Cosmic Orange";

		  
		  objArr[2][0]="nothing";
		  objArr[2][1]="Nothing Phone (3a) Lite (White, 128 GB) (8 GB RAM)";

		  
		return objArr;
		  
	  }
}
