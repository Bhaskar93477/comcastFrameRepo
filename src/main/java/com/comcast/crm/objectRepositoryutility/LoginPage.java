package com.comcast.crm.objectRepositoryutility;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.comcast.crm.generic.webdriverutility.WebdriverUtility;

public class LoginPage extends WebdriverUtility{

	
	
	WebDriver driver;
	public LoginPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	//Object Creation
	
	@FindBy(name="user_name")
	private WebElement usernameedit;
	
	@FindBy(name="user_password")
	private WebElement passwordedit;
	
	@FindBy(id="submitButton")
	private WebElement loginBtn;

	public WebElement getUsernameedit() {
		return usernameedit;
	}

	public WebElement getPasswordedit() {
		return passwordedit;
	}

	public WebElement getLoginBtn() {
		return loginBtn;
	}
	
	public void LoginToApp(String username,String password,String url) {
		driver.manage().window().maximize();
		waitForPageToLoad(driver);
		driver.get(url);
		usernameedit.sendKeys(username);
		passwordedit.sendKeys(password);
		loginBtn.click();
		
	}
}
