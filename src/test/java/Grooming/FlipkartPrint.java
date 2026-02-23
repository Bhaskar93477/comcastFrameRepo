package Grooming;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FlipkartPrint {
public static void main(String[] args) throws InterruptedException {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(16));
	driver.get("https://www.flipkart.com/");
	
//	System.out.println(driver.getTitle());
//	Thread.sleep(5000);
//	System.out.println(driver.getPageSource());
//	Thread.sleep(5000);
//	System.out.println(driver.getCurrentUrl());
//	Thread.sleep(5000);
	
//	driver.manage().window().setSize(new Dimension(0, 0));
	
	driver.findElement(By.xpath("//input[@type='text']")).sendKeys("mobiles");
	driver.findElement(By.xpath("//button[@type='submit']")).click();
	driver.findElement(By.xpath("//div[@class='T6hTMI']")).click();
	String parent = driver.getWindowHandle();
	Set<String> allids = driver.getWindowHandles();
	for(String id:allids) {
		driver.switchTo().window(id);
		if(!parent.equals(id)) {
		System.out.println(driver.getTitle());
		}
	}
	
}
}
