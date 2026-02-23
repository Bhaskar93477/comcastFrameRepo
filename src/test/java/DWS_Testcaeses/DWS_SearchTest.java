package DWS_Testcaeses;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import DWS_Pages.DWS_home;

public class DWS_SearchTest {
  @Test
  public void tc1() {
	  WebDriver driver=new ChromeDriver();
	  driver.manage().window().maximize();
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	  driver.get("https://demowebshop.tricentis.com/");
	  // Create an object of homepage and call methods
	  DWS_home homepage=new DWS_home(driver);
	  homepage.entersearchtext("mobiles");
	  homepage.clicksearchbutton();
	  driver.close();
  }
}
