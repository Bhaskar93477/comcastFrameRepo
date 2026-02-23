package ConfigurationAnnotation;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import generic.baseutility.BaseClass;

public class CreateContactTest extends BaseClass {

	
	
	@Test
	public void createConatact() {
		System.out.println("execute create Contact & verify");
	}
	
	@Test
	public void createConatactwithDate() {
		System.out.println("execute create ContactWithDate & verfiy");
	}
	
	
}
