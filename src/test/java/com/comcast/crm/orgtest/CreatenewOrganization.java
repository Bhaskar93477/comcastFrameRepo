package com.comcast.crm.orgtest;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.PageFactory;

import com.comcast.crm.generic.fileutility.EXcelUtility;
import com.comcast.crm.generic.fileutility.FileUtility;
import com.comcast.crm.generic.webdriverutility.JavaUtility;
import com.comcast.crm.objectRepositoryutility.CreatingNewOrganizationPage;
import com.comcast.crm.objectRepositoryutility.HomePage;
import com.comcast.crm.objectRepositoryutility.LoginPage;
import com.comcast.crm.objectRepositoryutility.OrganizationInfoPage;
import com.comcast.crm.objectRepositoryutility.OrganizationsPage;

public class CreatenewOrganization {

public static void main(String[] args) throws IOException {
		  
		
		FileUtility fLib=new FileUtility();
	    EXcelUtility eLib=new EXcelUtility();
		JavaUtility jLib=new JavaUtility();
		
		String browser = fLib.getDataFromPropertyFile("browser");
		String url = fLib.getDataFromPropertyFile("url");
		String username =fLib.getDataFromPropertyFile("username");
		String password = fLib.getDataFromPropertyFile("password");
		
		//create random class
		
		String orgName = eLib.getdataFromExcel("Sheet1", 1, 2) + jLib.getRandomNumber();
        String address=eLib.getdataFromExcel("Sheet1", 1, 3);

		// generate random number

		WebDriver driver=null;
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
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get(url);
		driver.manage().window().maximize();
        LoginPage lp=new LoginPage(driver);
        lp.LoginToApp("admin", "admin");
        	
        HomePage hp=new HomePage(driver);
        hp.getOrglink();
        hp.navigateToCampageionpage();
        
        OrganizationsPage op=new OrganizationsPage(driver);
        op.getCreatenewOrganization().click();
        
        CreatingNewOrganizationPage CNOP=new CreatingNewOrganizationPage(driver);
        CNOP.CreateOrg(orgName,address );
        
        
        OrganizationInfoPage OIP=new OrganizationInfoPage(driver);
        String actOrgname = OIP.getHeaderMsg().getText();
        
        if(actOrgname.contains(orgName)) {
        	  System.out.println(orgName +" is verfied ==pass");
        }else {
        	System.out.println(orgName+" is not verifief== fail");
        }
        
        hp.Logout();
        	driver.quit();
		
	}
}
