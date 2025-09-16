package com.adactin.qa.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	WebDriver driver;
	
	public LoginPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
@FindBy(id="username")
private WebElement userName;

@FindBy(id="password")
private WebElement password;

@FindBy(id="login")
private WebElement loginBtn;

@FindBy(linkText="Forgot Password?")
private WebElement forgotPasswordLinkText;

@FindBy(xpath="//b[contains(text(),'Invalid Login details or Your Password might have ')]")
private WebElement invalidLoginMsg;

//Action Methods

public void enterUsername(String username) {
	userName.sendKeys(username);
}

public void enterPassword(String pass) {
	password.sendKeys(pass);
}

public void clickOnLoginBtn() {
	loginBtn.click();
	
}

public boolean displayInvalidLoginMsg() {
	return invalidLoginMsg.isDisplayed();
}
}

