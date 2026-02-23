package PractiseTestng;

import java.io.File;
import java.io.IOException;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;


public class ListImpClass implements ISuiteListener,ITestListener{

@Override
public void onStart(ISuite suite) {
	// TODO Auto-generated method stub
	ISuiteListener.super.onStart(suite);
	System.out.println("Report configuration");
}

@Override
public void onTestStart(ITestResult result) {
	// TODO Auto-generated method stub
	ITestListener.super.onTestStart(result);
	System.out.println("Report backup");
}

@Override
public void onTestSuccess(ITestResult result) {
	// TODO Auto-generated method stub
	ITestListener.super.onTestSuccess(result);
	System.out.println("=====>"+result.getMethod().getMethodName()+"====END====");
}

@Override
public void onTestFailure(ITestResult result) {
	// TODO Auto-generated method stub
	//ITestListener.super.onTestFailure(result);
	
	String testName = result.getMethod().getMethodName();
	//EventFiringWebDriver edriver=new EventFiringWebDriver(BaseClass.sdriver);
	
	TakesScreenshot ts=(TakesScreenshot)InvoiceTestfailureTestScreenshot.driver;
	
	File srcfile = ts.getScreenshotAs(OutputType.FILE);
	
	String time= new Date().toString().replace(" ","_").replace(":","_");
    File desFile=new File("./ScreenShot/"+time+"homepage.png");
    try {
		org.openqa.selenium.io.FileHandler.copy(srcfile, desFile);
	} catch (IOException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
//    driver.close();
}

@Override
public void onFinish(ISuite suite) {
	// TODO Auto-generated method stub
	ISuiteListener.super.onFinish(suite);
}
}
