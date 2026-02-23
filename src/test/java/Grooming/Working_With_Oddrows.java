package Grooming;

import java.time.Duration;
import java.util.Iterator;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Working_With_Oddrows {

	@Test
    public void getRows() {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(16));

		driver.get("https://demoapps.qspiders.com/ui/table");
		
		List<WebElement> ele = driver.findElements(By.xpath("//tr[position() mod 2=1]"));
		
		for(int i=0;i<ele.size();i++) {
			System.out.println(ele.get(i).getText());
		}
	}
	
	@Test
	public void getRowsBYForEach() {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(16));

		driver.get("https://demoapps.qspiders.com/ui/table");
		
		List<WebElement> ele = driver.findElements(By.xpath("//tr[position() mod 2=1]"));
		
		for(WebElement rows:ele) {
			System.out.println(rows.getText());
		}
	}
	
	@Test
	public void getRowsBYLISt() {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(16));

		driver.get("https://demoapps.qspiders.com/ui/table");
		
		List<WebElement> ele = driver.findElements(By.xpath("//tr[position() mod 2=1]"));
		
		Iterator<WebElement> it=ele.listIterator();
		while(it.hasNext()) {
			String i=it.next().getText();
			System.out.println(i);
		}
	}
}


