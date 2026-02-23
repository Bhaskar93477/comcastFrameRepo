package DWS_Testcaeses;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import DWS_Pages.DWS_Registerpage;
import DWS_Pages.DWS_home;

public class DWS_RegisterTest {

	@Test
	public void TC2() {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demowebshop.tricentis.com/");
		
		// create object homepage
		DWS_home homepage=new DWS_home(driver);
		homepage.clickregisterlink();
		
		//create object of registerpage
		DWS_Registerpage registerpage=new DWS_Registerpage(driver);
		registerpage.clickGender();
		registerpage.enterfirstname("Bhaskar");
		registerpage.enterlastname("Raju");
		registerpage.enteremail("bhaskar.com");
		registerpage.enterpassword("bhaskar");
		registerpage.enterconfirmpassword("bhaskar");
		registerpage.clickonregister();
		driver.close();
	}
}
