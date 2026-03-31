package com.orange.hrm.ihelper;

import java.util.List;

import org.openqa.selenium.WebElement;

public interface ICalendar {

	void selectMonthAndYear(WebElement monthYear, WebElement next, String expectedMonthYear);

	void selectDate(List<WebElement> listDates, String expectedDate);

}
