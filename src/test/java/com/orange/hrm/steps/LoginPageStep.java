package com.orange.hrm.steps;

import com.orange.hrm.base.BaseTest;
import com.orange.hrm.pages.LoginPage;
import com.orange.hrm.reader.PropertyReader;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;

public class LoginPageStep {

	private LoginPage loginPage;
	private BaseTest baseTest;
	static TestContext testContext;

	// Constructor Dependency Injection concept to invoke objects.
	public LoginPageStep(BaseTest baseTest, LoginPage loginPage, TestContext testContext) {
		this.baseTest = baseTest;
		this.loginPage = loginPage;
		this.testContext = testContext;
	}

	@Given("user is on login page")
	public void user_is_on_login_page() throws InterruptedException {
		baseTest.initialization();

		Thread.sleep(7000);

	}

	@When("user enter valid username and password")
	public void user_enter_valid_username_and_password() {

		loginPage.enterUsernameAndPassword(PropertyReader.getProperty("USERNAME"),
				PropertyReader.getProperty("PASSWORD"));

		// Set values in Test Context
		testContext.setId("190919");

		testContext.set("id", "19191191");
	}

	@When("user click on login button")
	public void user_click_on_login_button() {

		loginPage.clickOnLoginButton();

	}

}
