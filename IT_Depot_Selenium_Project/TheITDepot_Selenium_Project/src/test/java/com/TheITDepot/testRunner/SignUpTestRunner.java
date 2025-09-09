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

plugin = {
		"html:target/htmlreports/SignUpTestReport.html",
		"json:target/jsonreports/SignUpTestReport.json",
		"junit:target/xmlreports/SignUpTestReport.xml"},

tags = "@SignUp"
)

public class SignUpTestRunner {

}
