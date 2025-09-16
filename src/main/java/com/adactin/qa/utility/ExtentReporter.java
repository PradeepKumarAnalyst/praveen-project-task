package com.adactin.qa.utility;

import java.io.File;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentReporter {
	
public static ExtentReports getExtentReport() {
	
	ExtentReports extentReports=new ExtentReports();
	File extentReportfile=new File(System.getProperty("user.dir")+"\\test-output\\ExtentReport\\extentReport.html");
	ExtentSparkReporter sparkReporter=new ExtentSparkReporter(extentReportfile);
	sparkReporter.config().setTheme(Theme.DARK);
	sparkReporter.config().setDocumentTitle("Adactin Report");
	sparkReporter.config().setReportName("AdactinHotelBooking");
	
	extentReports.attachReporter(sparkReporter);
	extentReports.setSystemInfo("Application Url: ", "https://adactinhotelapp.com/");
	extentReports.setSystemInfo("Browser name: ","Chrome");
	return extentReports;
}
}
