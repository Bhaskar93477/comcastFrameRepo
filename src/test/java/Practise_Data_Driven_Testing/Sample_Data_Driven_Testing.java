package Practise_Data_Driven_Testing;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class Sample_Data_Driven_Testing
{
	public static void main(String[] args) throws IOException 
	{
		File f=new File("C:\\Users\\ASUS\\eclipse-workspace\\ProjectMaven\\src\\test\\resources\\data\\commondata.properties");
		// get the java representation object of physical file
		FileInputStream fis = new FileInputStream(f.getAbsolutePath());
		// using property class , load all the key
		Properties proobj = new Properties();
		proobj.load(fis);
		// get the value based on key
		System.out.println(proobj.getProperty("browser"));
	}
}
