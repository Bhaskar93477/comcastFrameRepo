package com.comcast.crm.contacttest;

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

import com.comcast.crm.generic.fileutility.EXcelUtility;
import com.comcast.crm.generic.fileutility.FileUtility;
import com.comcast.crm.generic.webdriverutility.JavaUtility;
import com.comcast.crm.objectRepositoryutility.HomePage;

import generic.baseutility.BaseClass;
import io.netty.handler.timeout.TimeoutException;

public class CreateContactTest  extends BaseClass{

	public static void main(String[] args) throws IOException, InterruptedException {
		//Create Object
	
	    
		
		

		
		String lastName = eLib.getdataFromExcel("contact", 1, 2) + jLib.getRandomNumber();
		
		
		
		
		
		
		// Step 1Login to application
		
		
		
		
//         2.click on organization
		HomePage hp=new HomePage(driver);
		
		hp.getContactlink().click();;
		// 3.click create contact button
		ContactP
		try {
		    Alert alert = wait2.until(ExpectedConditions.alertIsPresent());
		    System.out.println("Alert text: " + alert.getText());
		    alert.accept();   // click OK
		} catch (TimeoutException e) {
		    System.out.println("No alert present");
		}

//		driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
		
		//verify header msg expected result
		Thread.sleep(2000);
		String lastname = driver.findElement(By.id("mouseArea_Last Name")).getText();
		if(lastname.equals(contactdata)) {
			System.out.println(contactdata + "is created==pass");
		}else {
			System.out.println(contactdata +"is not Created==fail");
		}
		// 5. logout
		
		driver.quit();
	}

}
