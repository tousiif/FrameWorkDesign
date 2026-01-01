package com.testCases;

import org.testng.annotations.Test;

import com.pageObjects.HomePage;
import com.pageObjects.PhonePDA;
import com.pageObjects.TestPage;
import com.testBase.BaseClass;

public class AddCart extends BaseClass {
	
	@Test(priority=1)
	public void login() 
	{
		log.info("Trying to Login Page");
		TestPage page= new TestPage(driver);
		page.setUserName("tousif.am@yopmail.com");
		page.setPassword("Jgd12345$");
		page.ClickLogin();
		log.info("Inside the Login Page");
	}
	
	@Test(priority=2)
	public void AddCartz() throws InterruptedException 
	{
		PhonePDA phone = new PhonePDA(driver);
		HomePage home = new HomePage(driver);
		home.PhonenPDALink();
		log.info("Before Adding Items to Cart");
		phone.clickAllAddToCartButtons();
		log.info("After Adding Items to Cart");
	}
	
	@Test(priority=3, dependsOnMethods="AddCartz")
	public void RemoveCartz() throws InterruptedException 
	{
		PhonePDA phone = new PhonePDA(driver);
		phone.ClickCart();
		int size = phone.getRemoveSize();
		System.out.println(size);
	}

}
