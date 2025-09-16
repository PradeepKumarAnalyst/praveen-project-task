package com.adactin.qa.listeners;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.adactin.qa.utility.ExtentReporter;
import com.adactin.qa.utility.Utilities;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

public class MyListeners implements ITestListener {
	ExtentReports extentReport;
	WebDriver driver;
	ExtentTest extentTest;


	@Override
	public void onTestStart(ITestResult result) {

		ExtentTest extentTest=extentReport.createTest(result.getName());
		extentTest.log(Status.INFO,result.getName() +" : Execution of project started");
		
	
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		
		 extentTest=extentReport.createTest(result.getName());
		
		
		
		
		extentTest.log(Status.PASS, result.getName()+" : Execution completed successfully");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		
		 extentTest=extentReport.createTest(result.getName());
		
		try {
			driver = (WebDriver)result.getTestClass().getRealClass().getDeclaredField("driver").get(result.getInstance());
		} catch (IllegalArgumentException | IllegalAccessException | NoSuchFieldException | SecurityException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		String destinationScreenShotPath=Utilities.getScreenShot(driver, result.getName());
		extentTest.addScreenCaptureFromPath(destinationScreenShotPath);
		
		extentTest.log(Status.INFO, result.getThrowable());
		extentTest.log(Status.FAIL, result.getName()+" : Execution failed");

	}

	@Override
	public void onTestSkipped(ITestResult result) {
		
		extentTest.log(Status.INFO, result.getThrowable());
		extentTest.log(Status.SKIP,result.getName()+" : Execution Skipped");
		
	}

	@Override
	public void onStart(ITestContext context) {
		
		extentReport=ExtentReporter.getExtentReport();
		

	}

	@Override
	public void onFinish(ITestContext context) {
		extentReport.flush();
		String pathOfExtentreport=System.getProperty("user.dir")+"\\test-output\\ExtentReport\\extentReport.html";
		File file=new File(pathOfExtentreport);
try {
	Desktop.getDesktop().browse(file.toURI());
} catch (IOException e) {
	// TODO Auto-generated catch block
	e.printStackTrace();
}
	}

	
}
