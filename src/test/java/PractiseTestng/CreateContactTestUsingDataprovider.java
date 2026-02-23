package PractiseTestng;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class CreateContactTestUsingDataprovider {

	
	@Test(dataProvider = "getData")
	public void createContactTest(String firstname,String lastname,  long phonenumber) {
		System.out.println("   firstname: "+firstname+"   lastname  "+lastname  +"  phone number  "+phonenumber);
	}
	
	  @DataProvider
	  public Object[][] getData(){
		  Object[][] objArr = new Object[3][3];
		  objArr[0][0]="deepak";
		  objArr[0][1]="hr";
		  objArr[0][2]=45678086;
		  
		  objArr[1][0]="hfyrf";
		  objArr[1][1]="hd";
		  objArr[1][2]=45954234;
		  
		  objArr[2][0]="bhaskark";
		  objArr[2][1]="by";
		  objArr[2][2]=457652;
		  
		return objArr;
		  
	  }
}
