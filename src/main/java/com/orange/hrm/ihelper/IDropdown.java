package com.orange.hrm.ihelper;

import java.util.List;

import org.openqa.selenium.WebElement;

public interface IDropdown {

	void selectByVisibleText(WebElement element, String visibleText);

	void selectByIndex(WebElement element, int index);

	void selectByValue(WebElement element, String value);

	void selectByValue(List<WebElement> listValues, String expectedValue);

}
