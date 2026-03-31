package com.orange.hrm.ihelper;

import java.time.Duration;

public interface IWebDriver {

	void get(String url);

	void maximize();

	void minimize();

	void pageLoadTimeout(Duration duration);

	void implicitlyWait(Duration duration);

	void deleteAllCookies();

	void close();

	void quit();

}
