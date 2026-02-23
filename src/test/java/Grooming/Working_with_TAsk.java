package Grooming;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Working_with_TAsk {
	@Test
	public void addtocart() {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(16));

	driver.get("https://demowebshop.tricentis.com/");
	
	driver.findElement(By.linkText("Build your own cheap computer")).click();
	driver.findElement(By.id("add-to-cart-button-72")).click();
//    Alert alert= driver.switchTo().alert();
//    String alerttext=alert.getText();
//    System.out.println(alerttext);
    
    WebElement message = driver.findElement(By.xpath("//p[@class='content']"));
    String text = message.getText();
    System.out.println(text);
	}
}
