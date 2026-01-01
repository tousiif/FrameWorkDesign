package com.pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {
	
	
	public HomePage(WebDriver driver) {
		super(driver);
	}
	@FindBy (xpath="//a[normalize-space()='Qafox.com']")
	WebElement HmePage;
	
	@FindBy (xpath="//a[@title='My Account']")
	WebElement MyAccount;
	
	@FindBy (xpath="//a[normalize-space()='Logout']")
	WebElement LogoutBtn;
	
	@FindBy (xpath="//a[normalize-space()='Continue']")
	WebElement LogoutContinuBtn;
	
	@FindBy (xpath="//a[normalize-space()='Phones & PDAs']")
	WebElement PhonenPDALink;
	
	public void MyAccount()
	{
		MyAccount.click();
	}
	public void LogoutBtn()
	{
		LogoutBtn.click();
	}
	public void LogoutContinueBtn()
	{
		LogoutContinuBtn.click();
	}
	public void PhonenPDALink()
	{
		PhonenPDALink.click();
	}
	

}
