package com.comcast.crm.orgtest;

import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.comcast.crm.generic.fileutility.EXcelUtility;
import com.comcast.crm.generic.fileutility.FileUtility;
import com.comcast.crm.generic.webdriverutility.JavaUtility;
import com.comcast.crm.generic.webdriverutility.WebdriverUtility;
import com.comcast.crm.objectRepositoryutility.CreatingNewOrganizationPage;
import com.comcast.crm.objectRepositoryutility.HomePage;
import com.comcast.crm.objectRepositoryutility.LoginPage;
import com.comcast.crm.objectRepositoryutility.OrganizationInfoPage;
import com.comcast.crm.objectRepositoryutility.OrganizationsPage;

public class DeleteOrganization {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		
		
	
	FileUtility fLib=new FileUtility();
    EXcelUtility eLib=new EXcelUtility();
	JavaUtility jLib=new JavaUtility();
	WebdriverUtility wLib=new WebdriverUtility();
	
	String browser = fLib.getDataFromPropertyFile("browser");
	String url = fLib.getDataFromPropertyFile("url");
	
	
	//create random class
	
	String orgName = eLib.getdataFromExcel("Sheet1", 10, 2) + jLib.getRandomNumber();
    String address=eLib.getdataFromExcel("Sheet1", 1, 3);
    
	// generate random number

	
	WebDriver driver=null;
	if (browser.equals("chrome")) {
		driver = new ChromeDriver();
	} else if (browser.equals("firefox")) {
		driver = new FirefoxDriver();
	} else  {
		driver = new EdgeDriver();
	} 

	
	
	// Step 1Login to application
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get(url);
	driver.manage().window().maximize();
    LoginPage lp=new LoginPage(driver);
    lp.LoginToApp("admin", "admin");
  
    	
    HomePage hp=new HomePage(driver);
    hp.navigateToCampageionpage();
    hp.getOrglink().click();
    
    OrganizationsPage op=new OrganizationsPage(driver);
    op.getCreatenewOrganization().click();
    
    CreatingNewOrganizationPage CNOP=new CreatingNewOrganizationPage(driver);
    CNOP.CreateOrg(orgName, address);
    
    
    
    OrganizationInfoPage OIP=new OrganizationInfoPage(driver);
    String actOrgname = OIP.getHeaderMsg().getText();
    
    //verification of organization
    if(actOrgname.contains(orgName)) {
    	  System.out.println(orgName +" is verfied ==pass");
    }else {
    	System.out.println(orgName+" is not verifief== fail");
    }
    
    //go back to organization page
    //search for organization
    //in dynamic webtable select and delete organization
    HomePage hp1=new HomePage(driver);
    hp1.getOrglink().click();;
    
    //Searchfor Organization
    op.getSearchEdt().sendKeys(orgName);
    wLib.Select(op.getSearchDD(), "Organization Name");
    op.getSearchButton();
    
    driver.findElement(By.xpath("//a[text()='"+orgName+"']/../../td[8]/a[text()='del']")).click();
        hp.Logout();
    
   
    	driver.quit();
	}
}

