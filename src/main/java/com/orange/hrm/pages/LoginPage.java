package com.orange.hrm.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.orange.hrm.utils.ElementUtils;

public class LoginPage extends BasePage {

	private ElementUtils elementUtils = new ElementUtils();

	@FindBy(name = "username")
	private WebElement username;

	@FindBy(name = "password")
	private WebElement password;

	@FindBy(xpath = "//button[normalize-space(text()='Login')]")
	private WebElement loginButton;

	public LoginPage() {
		PageFactory.initElements(driver, this);
	}


	public void enterUsernameAndPassword(String username, String password) {
		elementUtils.sendKeys(this.username, username);
		elementUtils.sendKeys(this.password, password);
	}

	public void clickOnLoginButton() {
		elementUtils.click(loginButton);
	}

}
