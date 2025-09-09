package com.TheITDepot.testRunner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

//Below annotation belongs to JUnit
@RunWith(Cucumber.class)

//the below Annotation belongs to the cucumber-JUnit
@CucumberOptions(features = "src/resources/features",
glue = {"com.TheITDepot.stepDefinition"},
monochrome = true,

plugin =  {"pretty", "html:target/cucumber-reports.html",
		"io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm",
		"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:",
		"html:target/htmlreports/loginTestReport.html",
		"json:target/jsonreports/loginTestReport.json",
		"junit:target/xmlreports/loginTestReport.xml"}
)

public class AllTestRunner {
//
}
