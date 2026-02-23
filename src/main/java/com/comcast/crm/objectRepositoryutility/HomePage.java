package com.comcast.crm.objectRepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {

	WebDriver driver;
	public HomePage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(linkText  = "Organizations")
	private WebElement orglink;
	
	@FindBy(linkText = "Contacts")
	private WebElement contactlink;
	
	@FindBy(linkText = "More")
	private WebElement morelink;
	
	@FindBy(linkText = "Campaigns")
	private WebElement campaogenslink;
	
	@FindBy(xpath = "//img[@src='themes/softed/images/user.PNG']")
	private WebElement adminimage;
	
	@FindBy(linkText = "Sign Out")
	private WebElement signoutlink;
	
	public WebElement getOrglink() {
		return orglink;
	}

	public WebElement getContactlink() {
		return contactlink;
	}

	public WebElement getMorelink() {
		return morelink;
	}

	public WebElement getCampaogenslink() {
		return campaogenslink;
	}
	
	public void navigateToCampageionpage() {
		Actions act=new Actions(driver);
		act.moveToElement(morelink).perform();
		campaogenslink.click();
	}
	
	public void Logout() {
		Actions act=new Actions(driver);
		act.moveToElement(adminimage);
		signoutlink.click();
	}
}
