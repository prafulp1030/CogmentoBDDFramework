package com.orange.hrm.steps;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import com.orange.hrm.utils.DriverFactory;
import com.orange.hrm.utils.DriverManager;

import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class Hooks {

	@Before
	public void beforeScenario() {
		String browsername = System.getProperty("browsername");
		DriverFactory.initDriver(browsername);
	}
	
	@AfterStep
	public void afterStep(Scenario scenario)
	{
		TakesScreenshot ts = (TakesScreenshot)DriverManager.getDriver();
		
		//it store screenshot in embedded format
		byte [] src = ts.getScreenshotAs(OutputType.BYTES);
		
		scenario.attach(src, "image/png", scenario.getName());
		
	}
	

	@After
	public void afterScenario() {
		DriverManager.getDriver().quit();
	}

}
