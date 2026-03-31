package com.orange.hrm.ihelper;

import org.openqa.selenium.WebElement;

public interface IWebElement {

	void click(WebElement element);

	void submit(WebElement element);

	void clear(WebElement element);

	void sendKeys(WebElement element, String value);

	String getText(WebElement element);

	String getAttribute(WebElement element, String key);

	boolean isDisplayed(WebElement element);

	boolean isSelected(WebElement element);

	boolean isEnabled(WebElement element);

	String getCssValue(WebElement element);

}
