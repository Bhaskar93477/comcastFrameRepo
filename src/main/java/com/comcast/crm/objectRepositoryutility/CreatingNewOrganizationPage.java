package com.comcast.crm.objectRepositoryutility;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import com.comcast.crm.generic.fileutility.EXcelUtility;
import com.comcast.crm.generic.fileutility.FileUtility;
import com.comcast.crm.generic.webdriverutility.JavaUtility;

public class CreatingNewOrganizationPage {

	
	WebDriver driver;
	public CreatingNewOrganizationPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(name= "accountname")
	private WebElement orgnameEdt;
	
	@FindBy(xpath = "//input[@title='Save [Alt+S]']")
	private WebElement saveBtn;
	
	
	@FindBy(xpath = "//textarea[@name='bill_street']")
	private WebElement addresswrite;
	
	@FindBy(name="industry")
	private WebElement industryselect;
	
	public WebElement getAddresswrite() {
		return addresswrite;
	}

	public WebElement getOrgname() {
		return orgnameEdt;
	}

	public WebElement getSaveBtn() {
		return saveBtn;
	}
	
	public void CreateOrg(String orgname,String Address) {
		orgnameEdt.sendKeys(orgname);
		addresswrite.sendKeys(Address);
		saveBtn.click();
	}
	
	public void CreateOrg(String orgname,String Address,String industry) {
		orgnameEdt.sendKeys(orgname);
		addresswrite.sendKeys(Address);
		Select sel= new Select(industryselect);
		sel.selectByVisibleText(industry);
		saveBtn.click();
	}
}

