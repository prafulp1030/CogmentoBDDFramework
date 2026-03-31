package com.orange.hrm.utils;

import java.time.Duration;

import com.orange.hrm.ihelper.IWebDriver;

public class WebDriverUtils implements IWebDriver {

	@Override
	public void get(String url) {
		DriverManager.getDriver().get(url);
	}

	@Override
	public void maximize() {

		DriverManager.getDriver().manage().window().maximize();
	}

	@Override
	public void minimize() {

		DriverManager.getDriver().manage().window().minimize();
	}

	@Override
	public void pageLoadTimeout(Duration duration) {

		DriverManager.getDriver().manage().timeouts().pageLoadTimeout(duration);
	}

	@Override
	public void implicitlyWait(Duration duration) {
		DriverManager.getDriver().manage().timeouts().implicitlyWait(duration);

	}

	@Override
	public void deleteAllCookies() {

		DriverManager.getDriver().manage().deleteAllCookies();
	}

	@Override
	public void close() {
		DriverManager.getDriver().close();
	}

	@Override
	public void quit() {

		DriverManager.getDriver().quit();
	}

}
