package com.orange.hrm.utils;

import org.openqa.selenium.WebElement;

import com.orange.hrm.ihelper.IWebElement;

public class ElementUtils implements IWebElement {

	private WaitUtils waitUtils = new WaitUtils();


	@Override
	public void click(WebElement element) {
		waitUtils.elementToBeClickable(element).click();
	}

	@Override
	public void submit(WebElement element) {

		waitUtils.elementToBeClickable(element).submit();
	}

	@Override
	public void clear(WebElement element) {
		waitUtils.visibilityOf(element).clear();
	}

	@Override
	public void sendKeys(WebElement element, String value) {

		waitUtils.visibilityOf(element).sendKeys(value);
	}

	@Override
	public String getText(WebElement element) {

		return waitUtils.visibilityOf(element).getText();
	}

	@Override
	public String getAttribute(WebElement element, String key) {

		return waitUtils.visibilityOf(element).getAttribute(key);
	}

	@Override
	public boolean isDisplayed(WebElement element) {

		return waitUtils.visibilityOf(element).isDisplayed();
	}

	@Override
	public boolean isSelected(WebElement element) {

		return waitUtils.visibilityOf(element).isSelected();
	}

	@Override
	public boolean isEnabled(WebElement element) {

		return waitUtils.visibilityOf(element).isEnabled();
	}

	@Override
	public String getCssValue(WebElement element) {
		return waitUtils.visibilityOf(element).getCssValue("backgroundColor");
	}

}
