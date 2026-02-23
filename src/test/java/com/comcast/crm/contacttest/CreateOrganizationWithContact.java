package com.comcast.crm.contacttest;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.Properties;
import java.util.Random;
import java.util.Set;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.comcast.crm.generic.fileutility.EXcelUtility;
import com.comcast.crm.generic.fileutility.FileUtility;
import com.comcast.crm.generic.webdriverutility.JavaUtility;
import com.comcast.crm.generic.webdriverutility.WebdriverUtility;

import io.netty.handler.timeout.TimeoutException;

public class CreateOrganizationWithContact {

	public static void main(String[] args) throws IOException {
		WebdriverUtility wLib=new WebdriverUtility();
		FileUtility fLib=new FileUtility();
	    EXcelUtility eLib=new EXcelUtility();
	    JavaUtility jLib=new JavaUtility();
	    
		String browser = fLib.getDataFromPropertyFile("browser");
		String url = fLib.getDataFromPropertyFile("url");
		String username =fLib.getDataFromPropertyFile("username");
		String password = fLib.getDataFromPropertyFile("password");
		
		//create random class
		String orgName = eLib.getdataFromExcel("contact", 7, 1)+ jLib.getRandomNumber();
		String lastName = eLib.getdataFromExcel("contact", 7, 2) + jLib.getRandomNumber();

		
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
		wLib.waitForPageToLoad(driver);
		
		
		driver.findElement(By.name("user_name")).sendKeys(username);
		driver.findElement(By.name("user_password")).sendKeys(password);
		driver.findElement(By.id("submitButton")).click();
        //navigate organization module
		driver.findElement(By.linkText("Organizations")).click();
		// click create organization button
		driver.findElement(By.xpath("//img[@alt='Create Organization...']")).click();
		//4. enter all the details and create new organization
		driver.findElement(By.xpath("//input[@name='accountname']")).sendKeys(orgdata);
		driver.findElement(By.xpath("//textarea[@name='ship_street']")).sendKeys(orgaddress);
		driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
		
		//verify header msg expected result
		String headerinfo = driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
		if(headerinfo.contains(orgName)) {
			System.out.println(orgName + "is created==pass");
		}else {
			System.out.println(orgName +"is not Created==fail");
		}
		
		//navigate organization module
		driver.findElement(By.linkText("Contacts")).click();
		// click create organization button
		driver.findElement(By.xpath("//img[@title='Create Contact...']")).click();
		//4. enter all the details and create new organization
		driver.findElement(By.xpath("//input[@name='lastname']")).sendKeys(orgName);
		driver.findElement(By.xpath("//input[@name='account_name']/following-sibling::img")).click();
		
				
		//switch to child window
	
		wLib.switchToTabOnUrl(driver, "module=Accounts");
		
		
		driver.findElement(By.name("search_text")).sendKeys(orgName);
		driver.findElement(By.name("search")).click();
		driver.findElement(By.xpath("//a[text()='"+orgName+"']")).click();
		
		//swith to parent window
		wLib.switchToTabOnUrl(driver, "Contacts&action");
		
		
		driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
		

		//verify header msg expected result
		String headerinfo1 = driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
		if(headerinfo1.equals(lastName)) {
			System.out.println(lastName + "is created==pass");
		}else {
			System.out.println(lastName +"is not Created==fail");
		}
		
		String actOrgname = driver.findElement(By.id("mouseArea_Organization Name")).getText();
		if(actOrgname.trim().equals(orgName)) {
			System.out.println(orgName + "is created==pass");
		}else {
			System.out.println(orgName +"is not Created==fail");
		}
//			
//		
		
		
		driver.quit();
	}
}