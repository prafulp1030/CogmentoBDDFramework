package com.orange.hrm.ihelper;

import org.openqa.selenium.WebElement;

public interface IWait {

	WebElement elementToBeClickable(WebElement element);

	WebElement visibilityOf(WebElement element);

}
