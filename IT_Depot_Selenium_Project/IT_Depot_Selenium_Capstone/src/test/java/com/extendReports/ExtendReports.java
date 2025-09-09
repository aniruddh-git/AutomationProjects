//package com.extendReports;
//
//import org.openqa.selenium.WebDriver;
//import org.testng.ITestResult;
//
//
//import com.aventstack.extentreports.ExtentReports;
//import com.aventstack.extentreports.Status;
//import com.aventstack.extentreports.reporter.ExtentSparkReporter;
//import com.base.Base;
//
//
//
//
//public class ExtendReports extends Base {
//	
//	private ExtendReports()
//	{}
//	
//	public static void createReport()
//	{
//	 reports=new ExtentReports();
//	 extentSparkReporter=new ExtentSparkReporter("reports/demo.html");
//	 reports.attachReporter(extentSparkReporter);
//	 
//	 extentTest= reports.createTest("ITDepotLoginHomePage");
//	 
//	}
//	
//	public static ExtentReports createTestResult(ITestResult iTestResult,WebDriver driver)
//	{
//		
//		if(iTestResult.getStatus() ==  ITestResult.SUCCESS)
//		{
//			
//		extentTest.log(Status.PASS, iTestResult.getTestClass()+" - "+iTestResult.getMethod().getMethodName());
//			
//		}
//		
//		if(iTestResult.getStatus() ==  ITestResult.FAILURE)
//		{
//			
//		extentTest.log(Status.FAIL, iTestResult.getTestClass()+" - "+iTestResult.getMethod().getMethodName());
//	
//		
//		
//		
//		extentTest.addScreenCaptureFromPath(file_Path);
//		
//		}
//		
//
//		
//		return reports;
//		
//	}
//	
//
//}
