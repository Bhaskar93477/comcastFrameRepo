package com.comcast.crm.generic.webdriverutility;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebdriverUtility {

	public void waitForPageToLoad(WebDriver driver) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	}
	
	public void waitForElement(WebDriver driver,WebElement element) {
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.visibilityOf(element));
	}
	
	public void switchToTabOnUrl(WebDriver driver,String partialUrl) {
		Set<String> set = driver.getWindowHandles();
		Iterator<String> it=set.iterator();
		
		while(it.hasNext()) {
			String windowid = it.next();
			driver.switchTo().window(windowid);
			
			String acturl = driver.getCurrentUrl();
			if(acturl.contains(partialUrl)) {
				break;
			}
		}
	}
	public void switchToTabOnTitle(WebDriver driver,String partialTitle) {
		Set<String> set = driver.getWindowHandles();
		Iterator<String> it=set.iterator();
		
		while(it.hasNext()) {
			String windowid = it.next();
			driver.switchTo().window(windowid);
			
			String acturl = driver.getTitle();
			if(acturl.contains(partialTitle)) {
				break;
			}
		}
	}
	public void switchToFrame(WebDriver driver,int index) {
	 driver.switchTo().frame(index);
	}
	public void switchToFrame(WebDriver driver,String nameID) {
		 driver.switchTo().frame(nameID);
		}
	public void switchToFrame(WebDriver driver,WebElement element) {
		 driver.switchTo().frame(element);
		}
	
	public void switchtoAlertAndAccept(WebDriver driver) {
		driver.switchTo().alert().accept();
	}
	
	public void switchtoAlertAndDismiss(WebDriver driver) {
		 driver.switchTo().alert().dismiss();
		}
	public void Select(WebElement element,String text) {
	    org.openqa.selenium.support.ui.Select sel=new org.openqa.selenium.support.ui.Select(element);
		 sel.selectByVisibleText(text);
		}
	public void Select(WebElement element,int index) {
	   org.openqa.selenium.support.ui.Select sel=new org.openqa.selenium.support.ui.Select(element);
		 sel.selectByIndex(index);
		}
	
	public void mouseMoveOnElement(WebDriver driver,WebElement element) {
		Actions act=new Actions(driver);
		act.moveToElement(element).perform();
	}
}
