package generic.baseutility;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import com.comcast.crm.generic.fileutility.EXcelUtility;
import com.comcast.crm.generic.fileutility.FileUtility;
import com.comcast.crm.generic.webdriverutility.JavaUtility;
import com.comcast.crm.objectRepositoryutility.HomePage;
import com.comcast.crm.objectRepositoryutility.LoginPage;

public class BaseClass {
	//Create Object
		public 	FileUtility fLib=new FileUtility();
		public     EXcelUtility eLib=new EXcelUtility();
		public    JavaUtility jLib=new JavaUtility();
	
		public WebDriver driver = null;
        public static WebDriver sdriver;
	
	@BeforeSuite
	public void CreateBS() throws EncryptedDocumentException, IOException {
		System.out.println("===conect dB . report config===");
		
	}
	
	
	@BeforeClass
	public void CreateBC() throws IOException {
		eLib.getdataFromExcel("Sheet1", 1, 2);
		String browser = fLib.getDataFromPropertyFile("browser");
		
		
		if (browser.equals("chrome")) {
			driver = new ChromeDriver();
		} else if (browser.equals("firefox")) {
			driver = new FirefoxDriver();
		} else if (browser.equals("edge")) {
			driver = new EdgeDriver();
		} else {
			driver = new ChromeDriver();
		}
		sdriver=driver;
	}
	@BeforeMethod
	public void CreateBM() throws IOException {
		System.out.println("=Login=");
		System.out.println("===Launch the browser===");
		String url = fLib.getDataFromPropertyFile("url");
		String username = fLib.getDataFromPropertyFile("username");
		String password = fLib.getDataFromPropertyFile("password");
		LoginPage lp=new LoginPage(driver);
		
		lp.LoginToApp(username, password, url);
	}
	
	@AfterMethod
	public void CreateAM() {
		System.out.println("=Logout=");
		HomePage hp=new HomePage(driver);
		hp.Logout();
	}
	
	
	@AfterClass
	public void CreateAC() {
		System.out.println("==Close the browser==");
		driver.quit(); 
	}
	
	@AfterSuite
	public void CreateAS() {
		System.out.println("==close db, report Backup===");
	}

}
