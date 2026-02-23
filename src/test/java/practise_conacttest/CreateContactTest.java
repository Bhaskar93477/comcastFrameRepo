package practise_conacttest;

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

public class CreateContactTest {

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
		String contactdata = wb.getSheet("contact").getRow(1).getCell(2).getStringCellValue()+randomint;
	
		//wb.close();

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
		driver.findElement(By.linkText("Contacts")).click();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(35));
		wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Contacts")));
		
		driver.findElement(By.xpath("//img[@alt='Create Contact...']")).click();
		// 3.click create organization button
		WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(35));
		wait1.until(ExpectedConditions.elementToBeClickable(By.xpath("//img[@alt='Create Organization...']")));
		driver.findElement(By.xpath("//img[@alt='Create Contact...']")).click();
		
		
		//4. enter all the details and create new organization
		driver.findElement(By.name("lastname")).sendKeys(contactdata);
	    
		WebDriverWait wait2 = new WebDriverWait(driver, Duration.ofSeconds(35));
		wait2.until(ExpectedConditions.elementToBeClickable(By.name("lastname")));
		
		driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
		WebDriverWait wait3 = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait3.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@title='Save [Alt+S]']")));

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
