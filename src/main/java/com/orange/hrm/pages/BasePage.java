package com.orange.hrm.pages;

import org.openqa.selenium.WebDriver;

import com.orange.hrm.utils.DriverManager;

public class BasePage {

	WebDriver driver;

	public BasePage() {
		driver = DriverManager.getDriver();
	}

}
