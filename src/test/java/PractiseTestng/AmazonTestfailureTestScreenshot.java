package PractiseTestng;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import generic.baseutility.BaseClass;

@Listeners(com.ninja.crm.listnersutility.ListenerPractice.class)
public class AmazonTestfailureTestScreenshot extends BaseClass{
	

	@Test
	public void createinvoice() {
		
      	sdriver=new ChromeDriver();
//		BaseClass.sdriver=driver;
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		String actTitle = driver.getTitle();
		System.out.println("step1");
		Assert.assertEquals(actTitle, "Amazon");
		System.out.println("step2");
	}
	
	/*@Test
	public void createinvoAmazon() {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		String actTitle = driver.getTitle();
		System.out.println("step1");
		Assert.assertEquals(actTitle, "Amazon");
		System.out.println("step2");
	}*/
}
