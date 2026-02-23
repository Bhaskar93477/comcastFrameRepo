package Practise_Data_Driven_Testing;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class AssignmentOrganization {
	public static void main(String[] args) throws IOException {
		File f=new File("C:\\Users\\ASUS\\eclipse-workspace\\ProjectMaven\\src\\test\\resources\\data\\commondata.properties");
		// get the java representation object of physical file
		FileInputStream fis = new FileInputStream(f.getAbsolutePath());
		Properties proobj=new Properties();

		proobj.load(fis);
		String browser=proobj.getProperty("browser");
		String url = proobj.getProperty("url");
		String username = proobj.getProperty("username");
		String password = proobj.getProperty("password");
		
		//Scanner sc=new Scanner(System.in);
		//System.out.println("browser");
//		browser=sc.next();
		WebDriver driver=null;
//		System.out.println(browser);
		if(browser.equals("chrome")) {
			driver = new ChromeDriver();
		}else if(browser.equals("firefox")) {
			driver =new FirefoxDriver();
			
		}else if(browser.equals("edge")) {
			driver =new EdgeDriver();
			
		}else {
			driver=new ChromeDriver();
		}
	
	
	driver.get(url);
	
	}
}
