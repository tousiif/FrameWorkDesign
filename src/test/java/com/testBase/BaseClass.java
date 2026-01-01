package com.testBase;

import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.time.Duration;
import java.util.Properties;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.Platform;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

public class BaseClass 
{
	public WebDriver driver;
	public Logger log;
	public Properties p;
	@BeforeClass
	@Parameters({"os","browser"})
	public void setUp(String os,String br) throws IOException
	{
		FileReader file = new FileReader("F:\\EC-WorkSpace\\FrameWorkDesign\\src\\test\\resources\\Config.properties");
		p=new Properties();
		p.load(file);
		log=LogManager.getLogger(this.getClass());
		if(p.getProperty("execution_env").equalsIgnoreCase("remote"))
		{
			DesiredCapabilities cap = new DesiredCapabilities();
			
			if(os.equalsIgnoreCase("windows"))
			{
				cap.setPlatform(Platform.WIN10);
			}
			else if(os.equalsIgnoreCase("mac"))
			{
				cap.setPlatform(Platform.MAC);
			}
			else
			{
				System.out.println("Invalid OS");
				return;
			}
			

			switch(br.toLowerCase())
			{
				case "chrome": cap.setBrowserName("chrome");break;
				case "firefox": cap.setBrowserName("firefox");break;
				case "edge": cap.setBrowserName("edge");break;
				default: System.out.println("Invalid Browser");return;
			}
			
			driver =new RemoteWebDriver(new URL("http://192.168.29.168:4444/wd/hub"),cap);
			
		}

		if(p.getProperty("execution_env").equalsIgnoreCase("local"))
		{
		switch(br.toLowerCase())
		{
			case "chrome": driver= new ChromeDriver();break;
			case "firefox": driver= new FirefoxDriver();break;
			case "edge": driver= new EdgeDriver();break;
			default: System.out.println("Invalid Browser");return;
		}
		}
				driver.get("https://tutorialsninja.com/demo/index.php?route=account/login");
				driver.manage().window().maximize();
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
	}
	
	@AfterClass
	void tearDown()
	{
		driver.close();
	}
}
