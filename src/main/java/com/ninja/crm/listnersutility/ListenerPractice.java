package com.ninja.crm.listnersutility;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import generic.baseutility.BaseClass;

public class ListenerPractice implements ITestListener,ISuiteListener{

	public ExtentReports reports;
	public ExtentTest test;
	@Override
	public void onStart(ISuite suite) {
	   ExtentSparkReporter spark=new ExtentSparkReporter("./ScreenShot/bug.png");
		spark.config().setDocumentTitle("LowerReport");
		spark.config().setReportName("vtigerReport");
		spark.config().setTheme(Theme.STANDARD);
		
		reports=new ExtentReports();
		reports.attachReporter(spark);
		reports.setSystemInfo("os", "window15");
		reports.setSystemInfo("browser", "chrome");
		reports.setSystemInfo("laptop", "asus");
		
	}

	@Override
	public void onFinish(ISuite suite) {
		reports.flush();
	}

	@Override
	public void onTestStart(ITestResult result) {
	String testcase = result.getMethod().getMethodName();
	//Reporter.log(testcase+"Excution started");
	 test = reports.createTest(testcase);
	test.log(Status.INFO, testcase+"Excution Started");
	
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		String testcase = result.getMethod().getMethodName();
		//Reporter.log(testcase+"Excution Passed");
		test.log(Status.PASS, testcase+"Excution Successfull");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		String testcase = result.getMethod().getMethodName();
	//	Reporter.log(testcase+"Excution Fail");
		test.log(Status.FAIL, testcase+"Excution Failed");
		TakesScreenshot tcs=(TakesScreenshot)BaseClass.sdriver;
//		File src = tcs.getScreenshotAs(OutputType.FILE);
//		File dst=new File("./ScreenShot/erroshot.png");
//		try {
//			FileHandler.copy(src, dst);
//		} catch (IOException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
		
		String base = tcs.getScreenshotAs(OutputType.BASE64);
		test.addScreenCaptureFromBase64String(base);
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		String testcase = result.getMethod().getMethodName();
		//Reporter.log(testcase+"Excution Skipped");
		test.log(Status.SKIP, testcase+"Excution Skipped");
	}

}
