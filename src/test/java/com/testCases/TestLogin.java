package com.testCases;

import org.testng.annotations.Test;

import com.pageObjects.TestPage;
import com.testBase.BaseClass;

public class TestLogin extends BaseClass
{
	
	@Test
	public void login() 
	{
		TestPage page= new TestPage(driver);
		page.setUserName("tousif.am@yopmail.com");
		page.setPassword("Jgd12345$");
		page.ClickLogin();
	}
}
