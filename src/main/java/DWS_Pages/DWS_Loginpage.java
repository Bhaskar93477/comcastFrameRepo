package DWS_Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DWS_Loginpage {

	public DWS_Loginpage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id = "Email")
	WebElement username;
	
	@FindBy(id = "Password")
	WebElement password;
	
	@FindBy(xpath = "//input[@type='submit']")
	WebElement LoginButton;
	
	public void enterusername(String usernamevalue) {
		username.sendKeys(usernamevalue);
	}
	
	public void enterpassword(String passwordval) {
		password.sendKeys(passwordval);
	}
	
	public void clickloginbutton() {
		LoginButton.click();
	}
}
