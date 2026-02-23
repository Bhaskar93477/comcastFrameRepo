package Grooming;

import java.time.Duration;
import java.util.Set;

import org.apache.poi.util.SystemOutLogger;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class Google {
	@Test
	public void suman()
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.get("https://www.google.com");
		String parent=driver.getWindowHandle();
		
		driver.findElement(By.name("q")).sendKeys("Epili Suman");
		Actions action = new Actions(driver);
		action.keyDown(Keys.ENTER).keyUp(Keys.ENTER).perform();
		
//		driver.findElement(By.xpath("recaptcha-checkbox-border")).click();
		Set<String> allwindows = driver.getWindowHandles();
		
		for(String winds:allwindows)
		{
			if(!winds.equals(parent)) {
				driver.switchTo().window(winds);
				System.out.println(driver.getTitle());  
			}
			driver.switchTo().window(parent);	
		}
		//driver.findElement(By.xpath("//div[@class='recaptcha-checkbox-border']")).click();
        
         
	}
}
