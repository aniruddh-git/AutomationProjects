package com.hm.base;

import java.io.PrintWriter;
import java.io.StringWriter;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
public class BaseTest {
	
	Logger logger=LogManager.getLogger(BaseTest.class);
	
	@AfterMethod
	public void LoggerMethod(ITestResult result)
	{
		if(result.getStatus() ==  ITestResult.FAILURE)
		{
			Throwable  throwable=result  .getThrowable();
		
			StringWriter stringWriter=new StringWriter();
		
		throwable.printStackTrace(new PrintWriter(stringWriter));
		
		logger.info(stringWriter.toString());
		
		}
	}	
}





