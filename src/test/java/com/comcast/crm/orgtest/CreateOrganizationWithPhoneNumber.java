package com.comcast.crm.orgtest;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.Random;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.netty.handler.timeout.TimeoutException;

public class CreateOrganizationWithPhoneNumber {
	public static void main(String[] args) throws IOException, InterruptedException {
		File f=new File("C:\\Users\\ASUS\\eclipse-workspace\\ProjectMaven\\Data\\commondata.properties");
		FileInputStream fir=new FileInputStream(f.getAbsolutePath());
		Properties pObj=new Properties();
		pObj.load(fir);
		
		String browser = pObj.getProperty("browser");
		String url = pObj.getProperty("url");
		String username = pObj.getProperty("username");
		String password = pObj.getProperty("password");
		
		//create random class
		Random random = new Random();
		int randomint = random.nextInt(100000);

		File f1 = new File("C:\\Users\\ASUS\\eclipse-workspace\\ProjectMaven\\Data\\WorkingwithExcelfile.xlsx"
				+ ""
				+ "");

		FileInputStream fis1 = new FileInputStream(f1.getAbsolutePath());
		Workbook wb = WorkbookFactory.create(fis1);
		String orgdata = wb.getSheet("Sheet1").getRow(1).getCell(2).getStringCellValue()+randomint;
		String address = wb.getSheet("Sheet1").getRow(1).getCell(3).getStringCellValue();
		String orgphnumber = wb.getSheet("Sheet1").getRow(7).getCell(3).getStringCellValue() ;
		wb.close();

		// generate random number

		WebDriver driver = null;
		if (browser.equals("chrome")) {
			driver = new ChromeDriver();
		} else if (browser.equals("firefox")) {
			driver = new FirefoxDriver();
		} else if (browser.equals("edge")) {
			driver = new EdgeDriver();
		} else {
			driver = new ChromeDriver();
		}

		
		// Step 1Login to application
		driver.get(url);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		
		driver.findElement(By.name("user_name")).sendKeys(username);
		driver.findElement(By.name("user_password")).sendKeys(password);
		driver.findElement(By.id("submitButton")).click();
//         2.click on organization
		driver.findElement(By.linkText("Organizations")).click();
		
		// 3.click create organization button
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(35));
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//img[@alt='Create Organization...']")));
		driver.findElement(By.xpath("//img[@alt='Create Organization...']")).click();
		
		//4. enter all the details and create new organization
		driver.findElement(By.xpath("//input[@name='accountname']")).sendKeys(orgdata);
		driver.findElement(By.xpath("//textarea[@name='ship_street']")).sendKeys(address);
	//	driver.findElement(By.xpath("//input[@class='crmbutton small save']")).click();
		driver.findElement(By.id("phone")).sendKeys(orgphnumber);
		
		driver.findElement(By.xpath("//input[@class='crmbutton small save']")).click();
		WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));

		try {
		    Alert alert = wait1.until(ExpectedConditions.alertIsPresent());
		    System.out.println("Alert text: " + alert.getText());
		    alert.accept();   // click OK
		} catch (TimeoutException e) {
		    System.out.println("No alert present");
		}

//		driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
		
		//verify header msg expected result
		Thread.sleep(2000);
		String phoneno = driver.findElement(By.xpath("//td[@id='mouseArea_Phone']")).getText();
		if(phoneno.equals(orgphnumber)) {
			System.out.println(orgdata + "is created==pass");
		}else {
			System.out.println(orgdata +"is not Created==fail");
		}
		// 5. logout
		Actions action = new Actions(driver);
		action.moveToElement(driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']"))).perform();
		driver.findElement(By.linkText("Sign Out")).click();
		driver.quit();
	}
}
