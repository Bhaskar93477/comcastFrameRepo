package practise_Org.test;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.Random;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

public class CreateOrganizationTest {

	
		public static void main(String[] args) throws IOException {
			File f=new File("C:\\Users\\ASUS\\eclipse-workspace\\ProjectMaven\\Data\\commondata.properties");
			FileReader fir=new FileReader(f.getAbsolutePath());
			Properties pObj=new Properties();
			pObj.load(fir);
			
			String browser = pObj.getProperty("browser");
			String url = pObj.getProperty("url");
			String username = pObj.getProperty("username");
			String password = pObj.getProperty("password");
			
			//create random class
			Random random = new Random();
			int Randomint = random.nextInt(1000);

			File f1 = new File("C:\\Users\\ASUS\\eclipse-workspace\\ProjectMaven\\Data\\WorkingwithExcelfile.xlsx");
            
			FileInputStream fis1 = new FileInputStream(f1.getAbsolutePath());
			Workbook wb = WorkbookFactory.create(fis1);
			String orgdata = wb.getSheet("Sheet1").getRow(1).getCell(2).getStringCellValue() + Randomint;
			String orgaddress = wb.getSheet("Sheet1").getRow(1).getCell(3).getStringCellValue(); 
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
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
			driver.manage().window().maximize();
			
			driver.findElement(By.name("user_name")).sendKeys(username);
			driver.findElement(By.name("user_password")).sendKeys(password);
			driver.findElement(By.id("submitButton")).click();

			driver.findElement(By.linkText("Organizations")).click();
			// click create organization button
			driver.findElement(By.xpath("//img[@alt='Create Organization...']")).click();
			//4. enter all the details and create new organization
			driver.findElement(By.xpath("//input[@name='accountname']")).sendKeys(orgdata);
			driver.findElement(By.xpath("//textarea[@name='ship_street']")).sendKeys(orgaddress);
			driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
			
			//verify header msg expected result
//			String headerinfo = driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
//			if(headerinfo.contains(orgdata)) {
//				System.out.println(orgdata + "is created==pass");
//			}else {
//				System.out.println(orgdata +"is not Created==fail");
//			}
//			
//			//verify orgname expected or not
//			String orgname = driver.findElement(By.id("dtlview_Organization Name")).getText();
//			if(orgname.equals(orgaddress)) {
//				System.out.println(orgaddress + "is created==pass");
//			}else {
//				System.out.println(orgaddress +"is not Created==fail");
//			}
			
			// 5. logout
//			Actions action = new Actions(driver);
//			action.moveToElement(driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']"))).perform();
//			driver.findElement(By.linkText("Sign Out")).click();
			//driver.quit();
		}
}
