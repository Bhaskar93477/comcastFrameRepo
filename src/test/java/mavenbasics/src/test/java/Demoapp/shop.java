package Demoapp;

import org.junit.runners.Parameterized.Parameters;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class shop {

	@Parameters("BROWSER")
	@Test(groups = "st")
	public void create12(String browser) throws InterruptedException {
	WebDriver driver=new ChromeDriver();
	driver=;
	driver.manage().window().maximize();
	driver.get("https://demo.guru99.com/test/delete_customer.php");
	Thread.sleep(2000);
	
	driver.findElement(By.name("cusid")).sendKeys("9786");
	driver.findElement(By.name("submit")).click();
	Thread.sleep(2000);
	}
	
	@Test(groups = "rt")
	public void crert12() {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.guru99.com/test/simple_context_menu.html");
		
		Actions action=new Actions(driver);
		WebElement rightclick=driver.findElement(By.xpath("(//span[contains(text(),'right')])[1]"));
		action.contextClick(rightclick).build().perform();
	}
}
