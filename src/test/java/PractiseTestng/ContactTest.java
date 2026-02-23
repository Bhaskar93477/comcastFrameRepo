package PractiseTestng;

import org.testng.annotations.Test;

public class ContactTest {

	@Test(priority = 1)
	public void createContact() {
		System.out.println("Create Contact --HDFC");
	}
	
	@Test(dependsOnMethods = "createContact")
	public void ModifyContact() {
		System.out.println("Create contact ICICI");
		System.out.println("modify contact  ICICI-->ICICI_1");
	}
	
	@Test(dependsOnMethods = "ModifyContact")
	public void DeleteContact() {
		System.out.println("Create UPI Contact");
		System.out.println("delete UPI contact");
	}
}
