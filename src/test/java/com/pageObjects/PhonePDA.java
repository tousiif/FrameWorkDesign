package com.pageObjects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class PhonePDA extends BasePage { 
	
	
	public PhonePDA(WebDriver driver) {
		super(driver);
	}

	@FindBy (xpath="(//span[@class='hidden-xs hidden-sm hidden-md'][normalize-space()='Add to Cart'])")
	List<WebElement> AddToCartButtons;
	
	@FindBy (xpath="//button[@title='Remove']")
	List<WebElement> ClickRemove;

	
	@FindBy (xpath="//span[@id='cart-total']")
	WebElement ClickCart;

	
	
	public void clickAllAddToCartButtons() throws InterruptedException {
	    for (WebElement button : AddToCartButtons) {
	        button.click();
	        Thread.sleep(3000);
	    }
	}
	public void ClickCart()
	{
		ClickCart.click();
	}
	public int getRemoveSize() throws InterruptedException
	{

        Thread.sleep(3000);
		return ClickRemove.size();
	}

	public void ClickRemove() throws InterruptedException {
	    for (WebElement button : ClickRemove) {
	        button.click();
	        Thread.sleep(3000);
	        ClickCart.click();
	    }
	}

}
