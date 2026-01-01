package com.pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class TestPage extends BasePage { 	
	
	public TestPage(WebDriver driver) {
		super(driver);
	}
	@FindBy(xpath="//input[@id='input-email']")
	WebElement txt_UserName;

	
	@FindBy(xpath="//input[@id='input-password']")
	WebElement txt_Password;

	
	@FindBy(xpath="//input[@value='Login']")
	WebElement btn_Login;
	
	public void setUserName(String user)
	{
		txt_UserName.sendKeys(user);
	}
	public void setPassword(String password)
	{
		txt_Password.sendKeys(password);
	}
	public void ClickLogin()
	{
		btn_Login.click();
	}

}
