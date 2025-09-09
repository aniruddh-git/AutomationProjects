package com.ScreenShots;

import java.io.File;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class CaptureScreenShots {
	
	WebDriver webDriver;

	
	public CaptureScreenShots(WebDriver driver){
		this.webDriver=driver;
	}
	
	public void screenshot(String screenshotname) {
		try {
			TakesScreenshot screenshot = ((TakesScreenshot) webDriver);
			File sourceFile = screenshot.getScreenshotAs(OutputType.FILE);
			File destination =new File(System.getProperty("user.dir") + "\\target\\Screenshots\\"+screenshotname+".png");
			FileUtils.copyFile(sourceFile,destination);
			System.out.println("capture done");
			}
			catch(Exception e) {
			System.out.println("Exception at Capture - Screenshot");
		}
	}


}
