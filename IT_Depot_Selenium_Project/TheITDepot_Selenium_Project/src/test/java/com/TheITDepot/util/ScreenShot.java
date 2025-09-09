package com.TheITDepot.util;

import java.io.File;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import com.TheITDepot.browser.Browser;

public class ScreenShot {
	
	WebDriver webDriver;
//	Browser browser = new Browser();
	
	public ScreenShot(WebDriver driver) {
		this.webDriver=driver;
	}
	public void screenshot(String name) {
		try {
			TakesScreenshot screenshot = ((TakesScreenshot) webDriver);
			File sourceFile = screenshot.getScreenshotAs(OutputType.FILE);
			File destination =new File(System.getProperty("user.dir") + "\\target\\Screenshots\\"+name+".png");
			FileUtils.copyFile(sourceFile,destination);
			System.out.println("capture done");
			}
			catch(Exception e) {
			System.out.println("Exception at Capture - Screenshot");
		}
	}
}
