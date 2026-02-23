package com.comcast.crm.generic.fileutility;

import java.io.FileReader;
import java.io.IOException;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

public class JsonUtility {

	public String getdatafromjsonfile(String key) throws IOException, ParseException {
		FileReader fir=new FileReader("./configAppdata/appCommonData.json/");
		JSONParser parser=new JSONParser();
		Object obj=parser.parse(new FileReader("C:\\Users\\ASUS\\eclipse-workspace\\ProjectMaven\\Data\\appCommonData.json"));
		
		JSONObject map= (JSONObject)obj;
		 String data=(String) map.get(key);
		 return data;
	}
	
	
}
