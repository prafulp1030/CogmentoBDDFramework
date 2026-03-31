package com.orange.hrm.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.orange.hrm.utils.ElementUtils;

public class PIMPage extends BasePage {

	private ElementUtils elementUtils = new ElementUtils();

	@FindBy(xpath = "//span[text()='PIM']")
	private WebElement pimLink;

	@FindBy(xpath = "//a[text()='Add Employee']")
	private WebElement addEmployeeButton;

	@FindBy(name = "firstName")
	private WebElement firstname;

	@FindBy(name = "lastName")
	private WebElement lastname;

	@FindBy(name = "middleName")
	private WebElement middleName;

	@FindBy(xpath = "//h6[text()='Add Employee']/following-sibling::form/descendant::div[@class='oxd-form-actions']/child::button/following-sibling::button")
	private WebElement saveButton;

	public PIMPage() {
		PageFactory.initElements(driver, this);
	}

	
	public void clickOnPIMLink() {
		elementUtils.click(pimLink);
	}

	public void clickOnAddEmployeeButton() {
		elementUtils.click(addEmployeeButton);
	}

	public void addEmployee(String firstName, String lastname) {
		elementUtils.sendKeys(this.firstname, firstName);
		elementUtils.sendKeys(this.lastname, lastname);
	}

	public void addEmployee(String firstName, String middleName, String lastname) {
		elementUtils.sendKeys(this.firstname, firstName);
		elementUtils.sendKeys(this.middleName, middleName);
		elementUtils.sendKeys(this.lastname, lastname);
	}

	public void clickOnSaveButton() {
		elementUtils.click(saveButton);
	}

}
