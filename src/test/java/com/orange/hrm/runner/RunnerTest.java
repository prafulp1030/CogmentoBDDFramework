package com.orange.hrm.runner;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
			features = "src/test/resources/features",
			glue = "com.orange.hrm.steps",
			dryRun = false,
			monochrome = true,
			plugin = {
					"rerun: failedScenarioFolder/failedScenario.txt",
					"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
					}
		
		)
public class RunnerTest extends AbstractTestNGCucumberTests{

	@Parameters({"browsername"})
	@BeforeClass
	public void setUp(@Optional(value="CHROME") String browsername)
	{
		
		System.setProperty("browsername", browsername);
		
		
	}
	
}
