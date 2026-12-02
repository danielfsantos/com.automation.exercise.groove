package com.automation.exercise.groove;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		features = "src/test/resources/features",
		glue = "com.automation.exercise.groove",
		plugin = { "pretty", "json:target/cucumber-report.json", "html:target/cucumber-report.html" })
public class TestRunner extends AbstractTestNGCucumberTests {
}
