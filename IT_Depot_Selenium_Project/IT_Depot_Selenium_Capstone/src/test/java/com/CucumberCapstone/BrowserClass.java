package com.CucumberCapstone;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class BrowserClass {
	
static WebDriver driver;
	
//	public BrowserClass(WebDriver driver)
//	{
//		this.driver = driver;
//	}
	
	public static WebDriver getChromeDriver()
	{
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofMillis(3000));
		
		return driver;
	}
	
	
//	public static WebDriver getEdgeDriver()
//	{
//		driver = new EdgeDriver();
//		driver.manage().window().maximize();
//		driver.manage().timeouts().implicitlyWait(Duration.ofMillis(3000));
//		
//		return driver;
//	}
}




