package Grooming;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class Working_Keys_js_sendkeys_Actions {

//	@Test
//	public void searchtext() throws InterruptedException {
//	WebDriver driver = new ChromeDriver();
//	driver.manage().window().maximize();
//	
//	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(16));
//
//	driver.get("https://demowebshop.tricentis.com/");
//	driver.findElement(By.id("small-searchterms")).sendKeys("computers");	
//  
//	}
//	
//	@Test
//	public void searchtextRobot() throws InterruptedException, AWTException {
//		WebDriver driver = new ChromeDriver();
//		driver.manage().window().maximize();
//		
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(16));
//
//		driver.get("https://demowebshop.tricentis.com/");
//		driver.findElement(By.id("small-searchterms"));
//		
//		Robot rb=new Robot();
//		rb.keyPress(KeyEvent.VK_C);
//		rb.keyRelease(KeyEvent.VK_C);
//		rb.keyPress(KeyEvent.VK_O);
//		rb.keyRelease(KeyEvent.VK_O);
//		rb.keyPress(KeyEvent.VK_M);
//		rb.keyRelease(KeyEvent.VK_M);
//		rb.keyPress(KeyEvent.VK_P);
//		rb.keyRelease(KeyEvent.VK_P);
//		rb.keyPress(KeyEvent.VK_U);
//		rb.keyRelease(KeyEvent.VK_U);
//		rb.keyPress(KeyEvent.VK_T);
//		rb.keyRelease(KeyEvent.VK_T);
//		rb.keyPress(KeyEvent.VK_E);
//		rb.keyRelease(KeyEvent.VK_E);
//		rb.keyPress(KeyEvent.VK_R);
//		rb.keyRelease(KeyEvent.VK_R);
//		}
//	
	 
	 @Test
	 public void Searchtext2() {
		 WebDriver driver=new ChromeDriver();
			driver.manage().window().maximize();
			driver.get("https://demowebshop.tricentis.com/");
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
			Actions	 action=new Actions(driver);
			WebElement searhtextfield=driver.findElement(By.id("small-searchterms"));
			//action.moveToElement(searhtextfield).click().sendKeys("Mobiles").build().perform();
			action.moveToElement(searhtextfield).click()
			.keyDown(Keys.SHIFT).sendKeys("Mobiles").keyUp(Keys.SHIFT).perform();
			driver.findElement(By.xpath("//input[@type='submit']")).click();
		}
}

