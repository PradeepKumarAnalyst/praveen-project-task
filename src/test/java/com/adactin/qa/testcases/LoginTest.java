package com.adactin.qa.testcases;



import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.adactin.qa.base.BaseClass;
import com.adactin.qa.pages.LoginPage;
//import com.adactin.qa.pages.SearchHotelPage;
import com.adactin.qa.utility.Utilities;

public class LoginTest extends BaseClass{
	public WebDriver driver;
	 LoginPage login;
	
	
	@AfterMethod
	public void tearDown() {
	driver.quit();
	}
	
	@BeforeMethod
	public void setUp() {
		 loadPropertyFile();
		 driver=initializeBrowserAndOpenUrl(pro.getProperty("browser"));
		 login=new LoginPage(driver);
	}
	
	@Test(priority=1)
public void loginWithValidCredentials() {
	

		login.enterUsername(pro.getProperty("validUsername"));
		login.enterPassword(pro.getProperty("validPassword"));

	login.clickOnLoginBtn();
	String actual=testdatapro.getProperty("searchhoteltitle");
	String expected=driver.getTitle();
	Assert.assertEquals(actual, expected);
	
	}
	@Test(priority=2,dataProvider="supplyExcelData")
	public void loginWithInvalidUsernameAndValidPassword(String username,String password) {
		
		login.enterUsername(username);
		login.enterPassword(password);
		login.clickOnLoginBtn();
			Assert.assertTrue(login.displayInvalidLoginMsg());
	
	}
	
	
	@DataProvider
	public Object[][] supplyExcelData() {
		Object[][] data=Utilities.getDataFromExcel("Login");
		return data;
	}
	
	
	@Test(priority=3)
	public void loginWithValidUsernameAndInvalidPassword() {
		login.enterUsername(pro.getProperty("validUsername"));
		login.enterPassword(testdatapro.getProperty("invalidPassword"));
		login.clickOnLoginBtn();

		Assert.assertTrue(login.displayInvalidLoginMsg());
	
	}
}
