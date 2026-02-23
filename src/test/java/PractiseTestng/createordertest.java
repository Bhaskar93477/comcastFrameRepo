package PractiseTestng;

import org.testng.annotations.Test;

public class createordertest {

	@Test(invocationCount = 10)
	public void CreateOrderTest() {
		System.out.println("Excute create order==>123");
	
	}
	
	@Test(enabled = false)
	public void BillingOrderTest() {
		System.out.println("Excute Billingorder==>123");
	}
}
