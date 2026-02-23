package DWS_Testcaeses;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import DWS_Pages.DWS_Loginpage;
import DWS_Pages.DWS_home;

public class DWS_LOginTest {
  
	@Test(groups = "ST")
	public void TC3() {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demowebshop.tricentis.com/");
		
		//Create an object of home page
		DWS_home homepage=new DWS_home(driver);
		homepage.clickLoginbutton();
		
		//Create object foe dws REgisterhomepage
		DWS_Loginpage loginpage=new DWS_Loginpage(driver);
		loginpage.enterusername("bhaskar.com");
		
		loginpage.enterpassword("bhaskar");
		
		loginpage.clickloginbutton();
		
		driver.close();
	}
}
