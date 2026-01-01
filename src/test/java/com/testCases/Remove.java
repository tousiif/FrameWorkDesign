package com.testCases;

import org.testng.annotations.Test;

import com.pageObjects.HomePage;
import com.pageObjects.TestPage;
import com.pageObjects.PhonePDA;
import com.testBase.BaseClass;

public class Remove extends BaseClass {
	
	@Test(priority=1)
	public void login() 
	{
		TestPage page= new TestPage(driver);
		page.setUserName("tousif.am@yopmail.com");
		page.setPassword("Jgd12345$");
		page.ClickLogin();
	}
	
	@Test(priority=2)
	public void AddCart() throws InterruptedException 
	{
		PhonePDA phone = new PhonePDA(driver);
		HomePage home = new HomePage(driver);
		home.PhonenPDALink();
		phone.clickAllAddToCartButtons();
	}

}
