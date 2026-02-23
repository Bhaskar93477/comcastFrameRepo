package dempac;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

import generic.baseutility.BaseClass;

public class Dismiss extends BaseClass{

	@Test
	public void create() throws InterruptedException {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://demowebshop.tricentis.com/");
	Thread.sleep(2000);
	
	driver.findElement(By.id("small-searchterms")).sendKeys("book");
	driver.findElement(By.xpath("//input[@type='submit']")).click();
	Thread.sleep(2000);
	}
	
	@Test
	public void crert() {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.guru99.com/test/simple_context_menu.html");
		
		Actions action=new Actions(driver);
		WebElement rightclick=driver.findElement(By.xpath("(//span[contains(text(),'right')])[1]"));
		action.contextClick(rightclick).build().perform();
	}
}
