package DWS_Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DWS_Registerpage {

	//constructor
	public  DWS_Registerpage(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(id = "gender-male")
	WebElement gender;
	
	@FindBy(id = "FirstName")
	WebElement firstname;
	
	@FindBy(id = "LastName")
	WebElement lastname;
	 
	@FindBy(id = "Email")
	WebElement email;
	
	@FindBy(id = "Password")
	WebElement password;
	
	@FindBy(id = "ConfirmPassword")
	WebElement confirmpassword;
	
	@FindBy(id = "register-button")
	WebElement registerbutton;
	
	public void clickGender() {
		gender.click();
	}
	public void enterfirstname(String firstnamevalue) {
		firstname.sendKeys(firstnamevalue);
	}
	
	public void enterlastname(String lastnamevalue) {
		lastname.sendKeys(lastnamevalue);
		
	}
	
	public void enteremail(String emailvalue) {
		email.sendKeys(emailvalue);
	}
	
	public void enterpassword(String passwordvalue) {
		password.sendKeys(passwordvalue);
	}
	
	public void enterconfirmpassword(String confirmpasswordvalue) {
		confirmpassword.sendKeys(confirmpasswordvalue);
	}
	
	public void clickonregister() {
		registerbutton.click();
	}
}
