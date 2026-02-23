package Practise_Data_Driven_Testing;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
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

public class CreateOrgTest {
	public static void main(String[] args) throws IOException, ParseException {
		JSONParser parser = new JSONParser();
		Object obj = parser
				.parse(new FileReader("C:\\Users\\ASUS\\eclipse-workspace\\ProjectMaven\\Data\\appCommonData.json"));

		JSONObject map = (JSONObject) obj;

		String browser = map.get("browser").toString();
		String url = map.get("url").toString();

		String username = map.get("username").toString();

		String password = map.get("password").toString();

		Random random = new Random();
		int Randomint = random.nextInt(1000);

		File f1 = new File("C:\\Users\\ASUS\\eclipse-workspace\\ProjectMaven\\Data\\WorkingwithExcelfile.xlsx");

		FileInputStream fis1 = new FileInputStream(f1.getAbsolutePath());
		Workbook wb = WorkbookFactory.create(fis1);
		String data = wb.getSheet("Sheet1").getRow(1).getCell(2).getStringCellValue() + Randomint;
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

		driver.findElement(By.linkText("Organizations")).click();
		// click create organization button
		driver.findElement(By.xpath("//img[@alt='Create Organization...']")).click();
		// enter all the details and create new organization
		driver.findElement(By.xpath("//input[@name='accountname']")).sendKeys("facebook");
		driver.findElement(By.xpath("//textarea[@name='ship_street']")).sendKeys("Hyderabad");
		driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
		// 5. logout
		Actions action = new Actions(driver);
		action.moveToElement(driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']"))).perform();
		driver.findElement(By.linkText("Sign Out")).click();
		driver.quit();

	}
}
