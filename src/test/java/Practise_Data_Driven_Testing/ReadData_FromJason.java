package Practise_Data_Driven_Testing;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

public class ReadData_FromJason {
   public static void main(String[] args) throws IOException, ParseException {
//	   
//	   File f=new File("C:\\Users\\ASUS\\eclipse-workspace\\ProjectMaven\\Data\\appCommonData.json");
//	   FileReader fid=new FileReader(f.getAbsolutePath());
	JSONParser parser=new JSONParser();
	Object obj=parser.parse(new FileReader("C:\\Users\\ASUS\\eclipse-workspace\\ProjectMaven\\Data\\appCommonData.json"));
	
	JSONObject map= (JSONObject)obj;
	//get the value feom json file using
	System.out.println(map.get("url"));
	System.out.println(map.get("browser"));
	System.out.println(map.get("timeout"));
	System.out.println(map.get("username"));
	System.out.println(map.get("password"));
	
	
	
}
}
