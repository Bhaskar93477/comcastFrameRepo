package practise_conacttest;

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

import io.netty.handler.timeout.TimeoutException;

public class CreateOrganizationWithContact {

	public static void main(String[] args) throws IOException {
		FileReader fir=new FileReader("‪C:\\Users\\ASUS\\eclipse-workspace\\ProjectMaven\\Data\\commondata.properties");
		Properties pObj=new Properties();
		pObj.load(fir);
		
		String browser = pObj.getProperty("browser");
		String url = pObj.getProperty("url");
		String username = pObj.getProperty("username");
		String password = pObj.getProperty("password");
//		
		//create random class
		Random random = new Random();
		int Randomint = random.nextInt(1000);

		File f1 = new File("C:\\Users\\ASUS\\eclipse-workspace\\ProjectMaven\\Data\\WorkingwithExcelfile.xlsx");

		FileInputStream fis1 = new FileInputStream(f1.getAbsolutePath());
		Workbook wb = WorkbookFactory.create(fis1);
		String orgdata = wb.getSheet("Sheet1").getRow(1).getCell(2).getStringCellValue() + Randomint;
		String orgaddress = wb.getSheet("Sheet1").getRow(1).getCell(3).getStringCellValue(); 
		String contactlastname = wb.getSheet("Sheet1").getRow(1).getCell(3).getStringCellValue()+Randomint; 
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
		if(headerinfo.contains(orgdata)) {
			System.out.println(orgdata + "is created==pass");
		}else {
			System.out.println(orgdata +"is not Created==fail");
		}
		
		//navigate organization module
		driver.findElement(By.linkText("Contacts")).click();
		// click create organization button
		driver.findElement(By.xpath("//img[@title='Create Contact...']")).click();
		//4. enter all the details and create new organization
		driver.findElement(By.xpath("//input[@name='lastname']")).sendKeys(contactlastname);
		driver.findElement(By.xpath("//input[@name='account_name']/following-sibling::img")).click();
		
		//switch to child window
		Set<String> set = driver.getWindowHandles();
		Iterator<String> it=set.iterator();
		
		while(it.hasNext()) {
			String windowid = it.next();
			driver.switchTo().window(windowid);
			
			String acturl = driver.getCurrentUrl();
			if(acturl.contains("module=Accounts")) {
				break;
			}
		}
		
		driver.findElement(By.name("search_text")).sendKeys(orgdata);
		driver.findElement(By.name("search")).click();
		driver.findElement(By.xpath("//a[text()='"+orgdata+"']")).click();
		
		Set<String> set1 = driver.getWindowHandles();
		Iterator<String> it1=set.iterator();
		
		while(it.hasNext()) {
			String windowid = it1.next();
			driver.switchTo().window(windowid);
			
			String acturl = driver.getCurrentUrl();
			if(acturl.contains("Contacts&action")) {
				break;
			}
		}
		
		driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
		

		//verify header msg expected result
		String headerinfo1 = driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
		if(headerinfo1.equals(contactlastname)) {
			System.out.println(contactlastname + "is created==pass");
		}else {
			System.out.println(contactlastname +"is not Created==fail");
		}
		
		String actOrgname = driver.findElement(By.id("mouseArea_Organization Name")).getText();
		if(actOrgname.trim().equals(orgdata)) {
			System.out.println(orgdata + "is created==pass");
		}else {
			System.out.println(orgdata +"is not Created==fail");
		}
//			
//		
		
		
		driver.quit();
	}
}