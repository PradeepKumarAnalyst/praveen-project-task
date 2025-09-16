package com.adactin.qa.base;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.openqa.selenium.safari.SafariDriver;

import com.adactin.qa.utility.Utilities;

public class BaseClass {

	WebDriver driver;
	public Properties pro,testdatapro;
	
	public void loadPropertyFile() {
		 pro=new Properties();
		 testdatapro=new Properties();
		File file=new File(System.getProperty("user.dir")+"\\src\\main\\java\\com\\adactin\\qa\\config\\config.properties");
		File datafile=new File(System.getProperty("user.dir")+"\\src\\main\\java\\com\\adactin\\qa\\testdata\\testdata.properties");
		try {
			FileInputStream fis=new FileInputStream(file);
			pro.load(fis);
			FileInputStream datafis=new FileInputStream(datafile);
			testdatapro.load(datafis);
		} catch (FileNotFoundException e) {
			
			e.printStackTrace();
		} catch (IOException e) {
			
			e.printStackTrace();
		}
	}
	
	public WebDriver initializeBrowserAndOpenUrl(String browser) {
 
		 
		 if(browser.equalsIgnoreCase("chrome"))
		 {
		 driver=new ChromeDriver();
		 }
		 else if(browser.equalsIgnoreCase("firefox"))
		 {
			 driver=new FirefoxDriver();
		 }
		 else if(browser.equalsIgnoreCase("safari"))
		 {
			 driver=new SafariDriver();
		 }
		 else if(browser.equalsIgnoreCase("Edge"))
		 {
			 driver=new EdgeDriver();
		 }
		 else if(browser.equalsIgnoreCase("Ie"))
		 {
			 driver=new InternetExplorerDriver();
		 }
		 
		 
		 driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(Utilities.IMPLICIT_WAIT_TIME));
			driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(Utilities.PAGE_LOAD_TIME));
			driver.get(pro.getProperty("Url"));
			
			return driver;
	}
}
