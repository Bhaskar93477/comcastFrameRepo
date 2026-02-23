package Grooming;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.decorators.WebDriverDecorator;
import org.testng.annotations.Test;

public class Amazon_ 
{
	@Test
	public void shoe() 
	{

		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(14));
		driver.get("https://www.amazon.in/");
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("shoes");
		driver.findElement(By.id("nav-search-submit-button")).click();
		WebElement shoe = driver.findElement(By.xpath("//span[@class='a-truncate-cut' and contains(text(),'Boldfit Badminton Shoes Shuttle Badminton Sh')]"));
		//System.out.println(shoe.getAttribute("aria-label"));
		shoe.click();
		//driver.close();
	}
}
