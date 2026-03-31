package com.orange.hrm.base;

import java.time.Duration;

import com.orange.hrm.reader.PropertyReader;
import com.orange.hrm.utils.DriverManager;
import com.orange.hrm.utils.WebDriverUtils;

public class BaseTest {

	public void initialization() {

		WebDriverUtils webDriver = new WebDriverUtils();

		webDriver.get(PropertyReader.getProperty("URL"));

		webDriver.maximize();

		webDriver.implicitlyWait(Duration.ofSeconds(30));

		webDriver.pageLoadTimeout(Duration.ofSeconds(30));

		webDriver.deleteAllCookies();

	}

}
