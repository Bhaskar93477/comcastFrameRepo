package Grooming;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Working_with_fileupload {
	@Test
	public void fileupoad()
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.get("https://demoqa.com/automation-practice-form");
//		driver.findElement(By.id("uploadPicture"))
//	      .sendKeys("C:\\Users\\ASUS\\OneDrive\\Documents\\photo.png");
		Dimension size = driver.manage().window().getSize();
		System.out.println("width"+size.getWidth());
		System.out.println("height"+size.getHeight());
		
		Dimension d = new Dimension(230, 120);
		driver.manage().window().getSize();
		System.out.println(driver.manage().window().getSize());
		File f=new File("Photo/car.jpg");
		System.out.println(f.getAbsolutePath());
		
		Point p=driver.manage().window().getPosition();
		System.out.println(p.getX());
		System.out.println(p.getY());
		 //driver.get
//		Point p1=new Point(100,200);
//       driver.manage().window().setPosition(p1);
		
//		System.out.println(f.exists());
		driver.findElement(By.id("uploadPicture"))
	      .sendKeys(f.getAbsolutePath());


	}
}
